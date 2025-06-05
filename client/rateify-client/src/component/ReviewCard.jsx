import MusicCard from "./MusicCard";
import { useState, useEffect } from "react";
import { addLikeToReview, getLikesCount } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";

export default function ReviewCard({ review, user, music, likesCount }) {
  const { userObject: activeUser } = useAuth();

  const [likes, setLikes] = useState(likesCount || 0);
  const [hasLiked, setHasLiked] = useState(
    review.likedUserIds?.includes(activeUser?.userId) || false
  );
  const [error, setError] = useState(null);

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

  return (
    <div
      className="review-card card shadow-sm border-0"
      onMouseEnter={e => e.currentTarget.classList.add('hover-shadow')}
      onMouseLeave={e => e.currentTarget.classList.remove('hover-shadow')}
    >
      <div>
        <h5 className="card-title username">{user?.username || "Anonymous"}</h5>

        <small className="review-id text-muted">
          Review ID: #{review.reviewId}
        </small>

        {music && <div className="mt-3"><MusicCard music={music} /></div>}

        <p className="card-text review-message mt-3">{review.message}</p>
      </div>

      <div className="d-flex align-items-center justify-content-between mt-4">
        <button
          onClick={handleLike}
          disabled={hasLiked}
          className={`btn fw-bold like-btn ${hasLiked ? "liked" : "not-liked"
            }`}
        >
          👍 {likes} Like{likes !== 1 ? "s" : ""}
        </button>

        <button className="btn btn-outline-light options-btn">
          Options
        </button>
      </div>

      {error && <div className="alert error-alert">{error}</div>}
    </div>
  );
}

// export default function ReviewCard({review, user, music}) {
//     return (
//         <li key={review.reviewId}>
//             <h2>{user && user.username}</h2>
//             <div>
//                 <div>{music && <MusicCard music={music}/>}</div>
//                 <p>{review.message}</p>
//             </div>
//             <div>
//                 {/* Need to figure out how to check if activeUser has liked this post */}
//                 <button>Likes: {review.likes}</button>
//                 {false && <button>Options</button>}
//             </div>
//         </li>
//     );
// }
