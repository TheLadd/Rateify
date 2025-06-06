import MusicCard from "./MusicCard";
import { useState, useEffect } from "react";
import { addLikeToReview, deleteReview, getLikesCount } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";
import { Link } from "react-router";

export default function ReviewCard({ review, user, music, likesCount, onDelete }) {
  const { userObject: activeUser } = useAuth();
  const [likes, setLikes] = useState(likesCount || 0);
  const [hasLiked, setHasLiked] = useState(
    review.likedUserIds?.includes(activeUser?.userId) || false
  );
  const [error, setError] = useState(null);
  const [confirmDelete, setConfirmDelete] = useState({ type: "", id: null });

  useEffect(() => {
    setHasLiked(review.likedUserIds?.includes(activeUser?.userId) || false);
  }, [activeUser, review]);

  useEffect(() => {
    refreshLikes();
  }, [review.reviewId]);

  async function refreshLikes() {
    try {
      const updatedCount = await getLikesCount(review.reviewId);
      setLikes(updatedCount);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleLike() {
    if (!activeUser) {
      setError("Please log in to like reviews.");
      return;
    }
    if (hasLiked) return;
    try {
      await addLikeToReview(review.reviewId, activeUser.userId);
      setHasLiked(true);
      setError(null);
      refreshLikes();
    } catch (err) {
      setError(err.message);
    }
  }

  const handleDeleteConfirmed = async () => {
    try {
      await deleteReview(review.reviewId);
      onDelete?.(); // call parent refresh logic
    } catch (error) {
      console.log(error);
    }

    setConfirmDelete({ type: "", id: null });
  };


  return (
    <div
      className="review-card card shadow-sm border-0"
      onMouseEnter={e => e.currentTarget.classList.add('hover-shadow')}
      onMouseLeave={e => e.currentTarget.classList.remove('hover-shadow')}
    >
      <div>
        <h5 className="card-title username">{user?.username || "Anonymous"}</h5>

        {music && <div className="mt-3"><MusicCard music={music} /></div>}

        <p className="card-text review-message mt-3">
          {[...Array(5)].map((_, i) => (
            <span key={i} style={{ color: i < review.rating ? "#FFD700" : "#444" }}>
              ★
            </span>
          ))}
        </p>
        <p className="card-text review-message mt-1">{review.message}</p>
      </div>

      <div className="review-actions d-flex flex-wrap justify-content-start align-items-center gap-2 mt-4">
        <button
          onClick={handleLike}
          disabled={hasLiked}
          className={`btn fw-bold like-btn ${hasLiked ? "liked" : "not-liked"}`}
        >
          👍 {likes} Like{likes !== 1 ? "s" : ""}
        </button>

        {activeUser && user && activeUser.userId === user.userId && (
          <>
            <Link
              to={`/review/form/${review.reviewId}`}
              state={music}
              className="btn btn-outline-warning"
            >
              Edit
            </Link>
            <button
              className="btn btn-outline-danger"
              onClick={() => setConfirmDelete({ type: "review", id: review.id })}
              data-bs-toggle="modal"
              data-bs-target="#confirmModal"
            >
              Delete
            </button>
          </>
        )}
      </div>


      {error && <div className="alert error-alert">{error}</div>}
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
                style={{ filter: "invert(1)" }}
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