import { useEffect, useState } from "react";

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

    setConfirmDelete({ type: "", id: null });
  };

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
                  onClick={() => setConfirmDelete({ type: "user", id: user.userId })}
                  data-bs-toggle="modal"
                  data-bs-target="#confirmModal"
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
                    Posted by: <strong>{reviewUser ? reviewUser.username : "Unknown"}</strong>
                  </p>
                  <p className="text-muted admin-date">
                    Date: {new Date(review.postedOn).toLocaleDateString()}
                  </p>
                  <button
                    className="btn btn-sm admin-delete-btn"
                    onClick={() => setConfirmDelete({ type: "review", id: review.reviewId })}
                    data-bs-toggle="modal"
                    data-bs-target="#confirmModal"
                  >
                    Delete Review
                  </button>
                </div>
              </div>
            </div>
          );
        })}
      </div>

      {/* CONFIRM DELETE MODAL */}
      <div
        className="modal fade"
        id="confirmModal"
        tabIndex="-1"
        aria-labelledby="confirmModalLabel"
        aria-hidden="true"
      >
        <div className="modal-dialog modal-dialog-centered admin-modal-dialog">
          <div className="modal-content admin-modal-content">
            <div className="modal-header border-0">
              <h5 className="modal-title admin-modal-title" id="confirmModalLabel">
                Confirm Delete
              </h5>
              <button
                type="button"
                className="btn-close btn-close-white"
                data-bs-dismiss="modal"
                aria-label="Close"
                style={{ filter: "invert(1)" }} /* keep this inline or move to CSS */
              ></button>
            </div>
            <div className="modal-body admin-modal-body">
              Are you sure you want to delete this <strong>{confirmDelete.type}</strong>?
            </div>
            <div className="modal-footer border-0">
              <button
                type="button"
                className="btn btn-outline-secondary admin-modal-btn-cancel"
                data-bs-dismiss="modal"
              >
                Cancel
              </button>
              <button
                type="button"
                className="btn admin-modal-btn-confirm"
                data-bs-dismiss="modal"
                onClick={handleDeleteConfirmed}
              >
                Confirm Delete
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
