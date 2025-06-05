import MusicCard from "./MusicCard";
import { useState, useContext, useEffect } from "react";
import { addLikeToReview } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";

export default function ReviewCard({ review, user, music, likesCount, refreshLikes }) {
  const { userObject: activeUser } = useAuth();

  const [hasLiked, setHasLiked] = useState(
    review.likedUserIds?.includes(activeUser?.userId) || false
  );

  // update hasLiked if activeUser or review changes
  useEffect(() => {
    setHasLiked(review.likedUserIds?.includes(activeUser?.userId) || false);
  }, [activeUser, review]);

  async function handleLike() {
    if (!activeUser) return alert("Please log in to like reviews.");
    if (hasLiked) return;

    try {
      await addLikeToReview(review.reviewId, activeUser.userId);
      setHasLiked(true);
      refreshLikes();
    } catch (err) {
      console.error("Failed to like review", err);
    }
  }

  return (
    <li>
      <h2>{user?.username}</h2>
      {music && <MusicCard music={music} />}
      <p>{review.message}</p>
      <button
        onClick={handleLike}
        disabled={hasLiked}
        style={{
          backgroundColor: hasLiked ? "#0d6efd" : "#e0e0e0",
          color: hasLiked ? "white" : "black",
          cursor: hasLiked ? "not-allowed" : "pointer",
          border: "none",
          padding: "8px 12px",
          borderRadius: "5px",
        }}
      >
        👍 Likes: {likesCount}
      </button>
      <button>Options</button>
    </li>
  );
}
