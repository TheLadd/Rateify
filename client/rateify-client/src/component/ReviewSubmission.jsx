import { useEffect, useState } from "react";
import { getMusicBySpotifyUri, getReviewById, postMusic, postReview, putReview } from "../api/backendApi";
import { Link, useLocation, useNavigate, useParams } from 'react-router-dom';
import MusicCard from "./MusicCard";
import Errors from "./Errors";
import Music from "../api/Music";
import { useAuth } from "../context/AuthContext";

export default function ReviewSubmission() {
    // Misc. Hooks
    const navigate = useNavigate();
    const location = useLocation();
    const { userObject: activeUser } = useAuth();
    
    console.log(location);
    // States
    const initReview = {
        rating: 0,
        message: ""
    };
    const initMusic = Music.from(location.state);
    const {reviewId} = useParams();
    const [music, setMusic] = useState(initMusic);
    const [review, setReview] = useState(initReview);
    const [errors, setErrors] = useState([]);

    console.log("Initial Music:");
    console.log(music);

    useEffect(() => {
        const hackyMusic = Music.from(location.state);  // Avoids making this call anytime any attribute of music is changed
        getMusicBySpotifyUri(hackyMusic.spotifyUri)
            .then(data => {
                // If song isn't found, post it
                if (!data) {
                    hackyMusic.musicId = undefined;
                    postMusic(hackyMusic)
                        .then(d => {
                            if (d.musicId) {
                                const postedMusic = Music.from(d);
                                setMusic(postedMusic);
                            }
                            else {
                                // Error on post music...
                                console.log("Error posting music!")
                                console.log(d);
                            }
                        })
                }

                // If it is, attach its musicId here
                else {
                    const existingMusic = Music.from({...hackyMusic});
                    existingMusic.musicId = data.musicId;
                    setMusic(existingMusic);
                }
            })
            .catch(console.log);
    }, []);

    useEffect(() => {
        if (reviewId) {
            console.log()
            console.log("Editting");
            getReviewById(reviewId)
                .then(setReview)
                .catch(console.log);
        } 
    }, [reviewId]);


    // Form Handlers
    const handleFormChange = (event) => {
        const newReview = {...review};
        newReview[event.target.name] = event.target.value;
        setReview(newReview);
    };


    const handleFormSubmit = async (event) => {
        event.preventDefault();
        
        if (!activeUser) {
            setErrors(["Please sign in to submit a review!"]);
            return;
        }

        if (!reviewId) {
            let postedOnString = new Date().toISOString().substring(0, 16);
            postedOnString = postedOnString.substring(0, 10) + " " + postedOnString.substring(11, 16);
            review.userId = activeUser.userId;  
            review.musicId = music.musicId;
            review.postedOn = postedOnString;
        }

        (reviewId ? putReview(review) : postReview(review))
            .then(data => {
                if (data.reviewId) {
                    navigate('/feed');
                } else {
                    setErrors(data);
                }
            })
            .catch(console.log);
    };


    return (
        <>
            <header>
                <h1>{reviewId > 0 ? "Update Review" : "Add Review"}</h1>
            </header>

            { errors.length > 0 && (<Errors errors={errors} />)}

            {music && <MusicCard music={music} />}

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
                    ></input>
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
                    ></input>
                </fieldset>
                <fieldset className="form-group">
                    <button
                        type="submit"
                        className="btn btn-outline-success mr-4"
                    >
                        {reviewId > 0 ? "Update" : "Add"}
                    </button>
                    <Link to={'/feed'} className="btn btn-outline">
                        Cancel
                    </Link>      
                </fieldset>
            </form>
        </>
    );
}