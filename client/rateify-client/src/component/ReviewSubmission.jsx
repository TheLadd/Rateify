import { useState } from "react";
import { postReview, putReview } from "../api/backendApi";
import { Link, useLocation, useNavigate, useParams } from 'react-router-dom';
import MusicCard from "./MusicCard";
import Errors from "./Errors";
import Music from "../api/Music";

export default function ReviewSubmission() {
    const location = useLocation();
    const music = Music.from(location.state);
    const initReview = {
        rating: 0,
        message: ""
    };

    console.log(location);
    
    const navigate = useNavigate();
    const {id} = useParams();
    const [review, setReview] = useState(initReview);
    const [errors, setErrors] = useState([]);


    const handleFormChange = (event) => {
        const newReview = {...review};
        newReview[event.target.name] = event.target.value;
        setReview(newReview);
    };


    const handleFormSubmit = (event) => {
        event.preventDefault();


        
        if (!id) {
            review.userId = 1;
            review.musicId = music.musicId;
            review.postedOn = Date.now();
        }

        (id ? putReview(review) : postReview(review))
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
                <h1>{id > 0 ? "Update Review" : "Add Review"}</h1>
            </header>

            { errors.length > 0 && (<Errors errors={errors} />)}

            <MusicCard music={music} />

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
                        {id > 0 ? "Update" : "Add"}
                    </button>
                    <Link to={'/feed'} className="btn btn-outline">
                        Cancel
                    </Link>      
                </fieldset>
            </form>
        </>
    );
}