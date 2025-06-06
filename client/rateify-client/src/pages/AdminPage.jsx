import { useEffect, useState } from "react";
import ConfirmDeleteModal from "../component/ConfirmDeleteModal";

export default function AdminPage() {
  const [users, setUsers] = useState([]);
  const [reviews, setReviews] = useState([]);
  const [confirmDelete, setConfirmDelete] = useState({ type: "", id: null });

  useEffect(() => {
    fetch("http://localhost:8080/api/user")
      .then((res) => res.json())
      .then(setUsers)
      .catch((err) => console.error("Failed to fetch users:", err));

    fetch("http://localhost:8080/api/review")
      .then((res) => res.json())
      .then((data) =>
        setReviews(
          data.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
        )
      )
      .catch((err) => console.error("Failed to fetch reviews:", err));
  }, []);

  const handleDeleteConfirmed = () => {
    const { type, id } = confirmDelete;

    if (type === "user") {
      fetch(`http://localhost:8080/api/user/${id}`, { method: "DELETE" }).then(
        (res) => {
          if (res.ok) setUsers((prev) => prev.filter((u) => u.userId !== id));
        }
      );
    }

    if (type === "review") {
      fetch(`http://localhost:8080/api/review/${id}`, {
        method: "DELETE",
      }).then((res) => {
        if (res.ok)
          setReviews((prev) => prev.filter((r) => r.reviewId !== id));
      });
    }

    // Reset after deletion
    setConfirmDelete({ type: "", id: null });

    // Hide modal programmatically via Bootstrap JS (optional if needed)
    const modalEl = document.getElementById("confirmModal");
    if (modalEl) {
      const modalInstance = window.bootstrap.Modal.getInstance(modalEl);
      if (modalInstance) modalInstance.hide();
    }
  };

  const openModalForDelete = (type, id) => {
    setConfirmDelete({ type, id });
  };

  // Single modal ID for bootstrap modal
  const modalId = "confirmModal";

  return (
    <div className="container py-5 admin-container">
      <h2 className="mb-4 admin-title">Admin Panel</h2>

      {/* USERS */}
      <h4 className="admin-section-header">Users</h4>
      <div className="row">
        {users.map((user) => (
          <div key={user.userId} className="col-md-4 mb-4">
            <div className="card admin-card">
              <div className="card-body">
                <h5 className="card-title admin-card-title">{user.username}</h5>
                <p className="card-text admin-card-text">
                  <strong>First Name:</strong> {user.firstName}
                  <br />
                  <strong>Last Name:</strong> {user.lastName}
                </p>
                <button
                  className="btn btn-sm admin-delete-btn"
                  onClick={() => openModalForDelete("user", user.userId)}
                  data-bs-toggle="modal"
                  data-bs-target={`#${modalId}`}
                >
                  Delete User
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* REVIEWS */}
      <h4 className="admin-section-header" style={{ marginTop: "3rem" }}>
        Reviews
      </h4>
      <div className="row">
        {reviews.map((review) => {
          const reviewUser = users.find((u) => u.userId === review.userId);

          return (
            <div key={review.reviewId} className="col-md-6 mb-4">
              <div className="card admin-card">
                <div className="card-body">
                  <h5 className="card-title admin-card-title">
                    Rating: {review.rating} ⭐
                  </h5>
                  <p className="card-text admin-card-text">{review.message}</p>
                  <p className="text-muted admin-posted-by mb-1">
                    Posted by:{" "}
                    <strong>{reviewUser ? reviewUser.username : "Unknown"}</strong>
                  </p>
                  <p className="text-muted admin-date">
                    Date: {new Date(review.postedOn).toLocaleDateString()}
                  </p>
                  <button
                    className="btn btn-sm admin-delete-btn"
                    onClick={() => openModalForDelete("review", review.reviewId)}
                    data-bs-toggle="modal"
                    data-bs-target={`#${modalId}`}
                  >
                    Delete Review
                  </button>
                </div>
              </div>
            </div>
          );
        })}
      </div>

      {/* Modal always rendered, controlled by Bootstrap */}
      <ConfirmDeleteModal
        id={modalId}
        type={confirmDelete.type}
        onConfirm={handleDeleteConfirmed}
        onCancel={() => setConfirmDelete({ type: "", id: null })}
      />
    </div>
  );
}
