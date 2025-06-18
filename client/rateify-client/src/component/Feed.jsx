import { useEffect, useState } from "react";
import { getAllReviews } from "../api/backendApi.js";
import ReviewCardList from "./ReviewCardList.jsx";

export default function Feed() {
  const [reviews, setReviews] = useState([]);
  const [activeCategory, setActiveCategory] = useState(0);

  const loadReviews = () => {
    getAllReviews()
      .then(setReviews)
      .catch(console.log);
  };

  useEffect(() => {
    loadReviews();
  }, []);

  const handleReviewDeleted = () => {
    loadReviews(); // Re-fetch reviews after deletion
  };

  return <ReviewCardList reviews={reviews} onReviewDeleted={handleReviewDeleted} />;
}
