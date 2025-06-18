import { useEffect, useState } from "react";
import {
    getMusicBySpotifyUri,
    getReviewById,
    postMusic,
    postReview,
    putReview
} from "../api/backendApi";
import { Link, useLocation, useNavigate, useParams } from 'react-router-dom';
import MusicCard from "./MusicCard";
import Errors from "./Errors";
import Music from "../api/Music";
import { useAuth } from "../context/AuthContext";

export default function ReviewSubmission() {
    const navigate = useNavigate();
    const location = useLocation();
    const { userObject: activeUser } = useAuth();

    const initReview = { rating: 0, message: "" };
    const initMusic = Music.from(location.state);
    const { reviewId } = useParams();

    const [music, setMusic] = useState(initMusic);
    const [review, setReview] = useState(initReview);
    const [errors, setErrors] = useState([]);
    const [musicReady, setMusicReady] = useState(false);

    // Load music from DB or add it if missing
    useEffect(() => {
        console.log("Location state:", location.state);
        const hackyMusic = Music.from(location.state);
        getMusicBySpotifyUri(hackyMusic.spotifyUri)
            .then(data => {
                if (!data) {
                    // Not found, add new music
                    hackyMusic.musicId = undefined;
                    postMusic(hackyMusic)
                        .then(d => {
                            if (d && d.musicId) {
                                setMusic(Music.from(d));
                                setMusicReady(true);
                            } else {
                                console.error("Failed to save music:", d);
                            }
                        })
                        .catch(err => {
                            console.error("Post music failed:", err);
                            setErrors(["Error saving music to database."]);
                        });
                } else {
                    // Found, set music
                    const existingMusic = Music.from({ ...hackyMusic });
                    existingMusic.musicId = data.musicId;
                    setMusic(existingMusic);
                    setMusicReady(true);
                }
            })
            .catch(err => {
                console.error("getMusicBySpotifyUri failed:", err);
                setErrors(["Could not fetch music from database."]);
            });
    }, []);

    // Load review if editing
    useEffect(() => {
        if (reviewId) {
            getReviewById(reviewId)
                .then(setReview)
                .catch(err => {
                    console.error("Failed to load review:", err);
                });
        }
    }, [reviewId]);

    const handleFormChange = (event) => {
        const newReview = { ...review };
        newReview[event.target.name] = event.target.value;
        setReview(newReview);
    };

    const handleFormSubmit = async (event) => {
        event.preventDefault();

        if (!activeUser) {
            setErrors(["Please sign in to submit a review!"]);
            return;
        }

        if (!music || !music.musicId || music.musicId <= 0) {
            setErrors(["Music is not ready yet. Please wait..."]);
            return;
        }

        if (!reviewId) {
            let postedOnString = new Date().toISOString().substring(0, 16);
            postedOnString = postedOnString.substring(0, 10) + " " + postedOnString.substring(11, 16);
            review.userId = activeUser.userId;
            review.musicId = music.musicId;
            review.postedOn = postedOnString;
        }

        const apiCall = reviewId ? putReview(review) : postReview(review);
        apiCall
            .then(data => {
                if (data.reviewId) {
                    navigate("/feed");
                } else {
                    setErrors(data);
                }
            })
            .catch(err => {
                console.error("Review submission failed:", err);
                setErrors(["Failed to submit review."]);
            });
    };

    return (
        <>
            <header>
                <h1>{reviewId ? "Update Review" : "Add Review"}</h1>
            </header>

            {errors.length > 0 && <Errors errors={errors} />}
            {!musicReady && <p>Loading music data...</p>}
            {musicReady && music && <MusicCard music={music} />}

            {musicReady && (
                <form onSubmit={handleFormSubmit}>
                    <fieldset className="form-group">
                        <label htmlFor="rating">Rating</label>
                        <input
                            className="form-control"
                            type="number"
                            id="rating"
                            name="rating"
                            value={review.rating}
                            onChange={handleFormChange}
                        />
                    </fieldset>
                    <fieldset className="form-group">
                        <label htmlFor="message">Message</label>
                        <input
                            className="form-control"
                            type="text"
                            id="message"
                            name="message"
                            value={review.message}
                            onChange={handleFormChange}
                        />
                    </fieldset>
                    <fieldset className="form-group">
                        <button
                            type="submit"
                            className="btn review-submit-btn mr-4"
                        >
                            {reviewId ? "Update" : "Add"}
                        </button>
                        <Link to={"/feed"} className="btn cancel-btn">
                            Cancel
                        </Link>
                    </fieldset>
                </form>
            )}
        </>
    );
}
