import { useEffect, useState } from "react";
import { findMusicById, getAllReviews, getMusicsByIds, getUsersByIds } from "../api/backendApi.js";
import ReviewCardList from "./ReviewCardList.jsx";

export default function Feed() {    
    const [reviews, setReviews] = useState([]);
    const [activeCategory, setActiveCategory] = useState(0);

    useEffect(() => {
        getAllReviews()
            .then(setReviews)
            .catch(console.log);
    }, []);

    return <ReviewCardList reviews={reviews} />;
}