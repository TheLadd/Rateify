import { useEffect, useState } from "react";
import { findMusicById, getAllReviews, getMusicsByIds, getUsersByIds } from "../api/backendApi.js";
import ReviewCardList from "./ReviewCardList.jsx";

export default function Feed() {    
    const [reviews, setReviews] = useState([]);

    useEffect(() => {
        getAllReviews()
            .then(setReviews)
            .catch(console.log);
    }, []);

    return <ReviewCardList reviews={reviews} />;
}