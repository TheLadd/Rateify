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
    <div
      className="container py-5"
      style={{
        maxWidth: "960px",
        color: "#00ff88",
        fontFamily: "'Segoe UI', Tahoma, Geneva, Verdana, sans-serif",
      }}
    >
      <h2
        className="mb-4"
        style={{ fontWeight: "700", fontSize: "2.5rem", letterSpacing: "1.2px" }}
      >
        Admin Panel
      </h2>

      {/* USERS */}
      <h4
        style={{
          borderBottom: "2px solid #00ff88",
          paddingBottom: "0.25rem",
          marginBottom: "1.5rem",
          fontWeight: "600",
        }}
      >
        Users
      </h4>
      <div className="row">
        {users.map((user) => (
          <div key={user.userId} className="col-md-4 mb-4">
            <div
              className="card"
              style={{
                backgroundColor: "#121212",
                border: "1px solid #00ff88",
                boxShadow: "0 0 12px rgba(0,255,136,0.3)",
                borderRadius: "12px",
                transition: "transform 0.2s ease",
              }}
              onMouseEnter={(e) => (e.currentTarget.style.transform = "scale(1.03)")}
              onMouseLeave={(e) => (e.currentTarget.style.transform = "scale(1)")}
            >
              <div className="card-body">
                <h5
                  className="card-title"
                  style={{ fontWeight: "700", color: "#00ff88" }}
                >
                  {user.username}
                </h5>
                <p className="card-text" style={{ color: "#a0f4b9" }}>
                  <strong>First Name:</strong> {user.firstName}
                  <br />
                  <strong>Last Name:</strong> {user.lastName}
                </p>
                <button
                  className="btn btn-danger btn-sm"
                  style={{
                    borderColor: "#00ff88",
                    backgroundColor: "transparent",
                    color: "#00ff88",
                    fontWeight: "600",
                    transition: "all 0.3s ease",
                  }}
                  onClick={() => setConfirmDelete({ type: "user", id: user.userId })}
                  data-bs-toggle="modal"
                  data-bs-target="#confirmModal"
                  onMouseEnter={(e) => {
                    e.currentTarget.style.backgroundColor = "#00ff88";
                    e.currentTarget.style.color = "#0f0f0f";
                  }}
                  onMouseLeave={(e) => {
                    e.currentTarget.style.backgroundColor = "transparent";
                    e.currentTarget.style.color = "#00ff88";
                  }}
                >
                  Delete User
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* REVIEWS */}
      <h4
        style={{
          borderBottom: "2px solid #00ff88",
          paddingBottom: "0.25rem",
          marginTop: "3rem",
          marginBottom: "1.5rem",
          fontWeight: "600",
        }}
      >
        Reviews
      </h4>
      <div className="row">
        {reviews.map((review) => {
          const reviewUser = users.find((u) => u.userId === review.userId);

          return (
            <div key={review.reviewId} className="col-md-6 mb-4">
              <div
                className="card"
                style={{
                  backgroundColor: "#121212",
                  border: "1px solid #00ff88",
                  boxShadow: "0 0 12px rgba(0,255,136,0.3)",
                  borderRadius: "12px",
                  transition: "transform 0.2s ease",
                }}
                onMouseEnter={(e) => (e.currentTarget.style.transform = "scale(1.03)")}
                onMouseLeave={(e) => (e.currentTarget.style.transform = "scale(1)")}
              >
                <div className="card-body">
                  <h5
                    className="card-title"
                    style={{ fontWeight: "700", color: "#00ff88" }}
                  >
                    Rating: {review.rating} ⭐
                  </h5>
                  <p className="card-text" style={{ color: "#a0f4b9" }}>
                    {review.message}
                  </p>
                  <p className="text-muted mb-1" style={{ color: "#66ffaa" }}>
                    Posted by:{" "}
                    <strong>
                      {reviewUser ? reviewUser.username : "Unknown"}
                    </strong>
                  </p>
                  <p
                    className="text-muted"
                    style={{ fontSize: "0.9rem", color: "#55cc77" }}
                  >
                    Date: {new Date(review.postedOn).toLocaleDateString()}
                  </p>
                  <button
                    className="btn btn-danger btn-sm"
                    style={{
                      borderColor: "#00ff88",
                      backgroundColor: "transparent",
                      color: "#00ff88",
                      fontWeight: "600",
                      transition: "all 0.3s ease",
                    }}
                    onClick={() =>
                      setConfirmDelete({ type: "review", id: review.reviewId })
                    }
                    data-bs-toggle="modal"
                    data-bs-target="#confirmModal"
                    onMouseEnter={(e) => {
                      e.currentTarget.style.backgroundColor = "#00ff88";
                      e.currentTarget.style.color = "#0f0f0f";
                    }}
                    onMouseLeave={(e) => {
                      e.currentTarget.style.backgroundColor = "transparent";
                      e.currentTarget.style.color = "#00ff88";
                    }}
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
        <div
          className="modal-dialog modal-dialog-centered"
          style={{ maxWidth: "400px" }}
        >
          <div
            className="modal-content"
            style={{
              backgroundColor: "#121212",
              border: "2px solid #00ff88",
              borderRadius: "12px",
              color: "#00ff88",
              boxShadow: "0 0 15px rgba(0, 255, 136, 0.7)",
            }}
          >
            <div className="modal-header border-0">
              <h5
                className="modal-title"
                id="confirmModalLabel"
                style={{ fontWeight: "700" }}
              >
                Confirm Delete
              </h5>
              <button
                type="button"
                className="btn-close btn-close-white"
                data-bs-dismiss="modal"
                aria-label="Close"
                style={{ filter: "invert(1)" }}
              ></button>
            </div>
            <div
              className="modal-body"
              style={{ fontSize: "1.1rem", color: "#a0f4b9" }}
            >
              Are you sure you want to delete this <strong>{confirmDelete.type}</strong>?
            </div>
            <div className="modal-footer border-0">
              <button
                type="button"
                className="btn btn-outline-secondary"
                data-bs-dismiss="modal"
                style={{
                  borderColor: "#00ff88",
                  color: "#00ff88",
                  fontWeight: "600",
                }}
              >
                Cancel
              </button>
              <button
                type="button"
                className="btn btn-danger"
                data-bs-dismiss="modal"
                onClick={handleDeleteConfirmed}
                style={{
                  backgroundColor: "#00ff88",
                  borderColor: "#00ff88",
                  color: "#0f0f0f",
                  fontWeight: "700",
                }}
                onMouseEnter={(e) => (e.currentTarget.style.backgroundColor = "#00dd77")}
                onMouseLeave={(e) => (e.currentTarget.style.backgroundColor = "#00ff88")}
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
