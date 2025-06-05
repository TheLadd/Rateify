import { useEffect, useState } from "react";

function AdminPage() {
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
    <div className="container py-5">
      <h2 className="mb-4">Admin Panel</h2>

      {/* USERS */}
      <h4>Users</h4>
      <div className="row">
        {users.map((user) => (
          <div key={user.userId} className="col-md-4 mb-3">
            <div className="card shadow-sm">
              <div className="card-body">
                <h5 className="card-title">{user.username}</h5>
                <p className="card-text">
                  <strong>First Name:</strong> {user.firstName}<br />
                  <strong>Last Name:</strong> {user.lastName}
                </p>
                <button
                  className="btn btn-outline-danger btn-sm"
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
      <h4 className="mt-5">Reviews</h4>
      <div className="row">
        {reviews.map((review) => {
        const reviewUser = users.find((u) => u.userId === review.userId);
        
        return (
          <div key={review.reviewId} className="col-md-6 mb-3">
            <div className="card shadow-sm">
              <div className="card-body">
                <h5 className="card-title">Rating: {review.rating} ⭐</h5>
                <p className="card-text">{review.message}</p>
                <p className="text-muted mb-1">
                  Posted by: <strong>{reviewUser ? reviewUser.username : "Unknown"}</strong>
                </p>
                <p className="text-muted" style={{ fontSize: "0.9rem" }}>
                  Date: {new Date(review.postedOn).toLocaleDateString()}
                </p>
                <button
                  className="btn btn-outline-danger btn-sm"
                  onClick={() =>
                    setConfirmDelete({ type: "review", id: review.reviewId })
                  }
                  data-bs-toggle="modal"
                  data-bs-target="#confirmModal"
                >
                  Delete Review
                </button>
              </div>
            </div>
          </div>
        );})}
      </div>

      {/* CONFIRM DELETE MODAL */}
      <div
        className="modal fade"
        id="confirmModal"
        tabIndex="-1"
        aria-labelledby="confirmModalLabel"
        aria-hidden="true"
      >
        <div className="modal-dialog">
          <div className="modal-content">
            <div className="modal-header">
              <h5 className="modal-title" id="confirmModalLabel">
                Confirm Delete
              </h5>
              <button
                type="button"
                className="btn-close"
                data-bs-dismiss="modal"
                aria-label="Close"
              ></button>
            </div>
            <div className="modal-body">
              Are you sure you want to delete this {confirmDelete.type}?
            </div>
            <div className="modal-footer">
              <button
                type="button"
                className="btn btn-secondary"
                data-bs-dismiss="modal"
              >
                Cancel
              </button>
              <button
                type="button"
                className="btn btn-danger"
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

export default AdminPage;
