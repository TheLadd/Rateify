import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import ReviewCard from "./ReviewCard";
import {  getLikesCounts, getMusicById } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";
import Music from "../api/Music";

export default function UserProfilePage() {

    const DEFAULT_USER = {
        username: "",
        passwordHash: "",
        firstName: "",
        lastName: "",
        email: "",
        phone: ""
    };

    //set state
    const [userProfile, setUserProfile] = useState({});
    const [likesCount, setLikesCounts] = useState([]);
    const { userObject: activeUser } = useAuth();

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    const navigate = useNavigate();

    const id = activeUser?.userId;

    //render user data on mount
    useEffect(() => {

            fetch(`${base_url}/${id}`)
                .then((response) => {
                    if(response.status === 200) {
                        return response.json();
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUS(response.status));
                    }
                })
                .then(data => 
                    setUserProfile(data)
                )
                .catch(console.log)
    }, []);


    //delete user profile
    const handleDeleteUser = (userId) => {

        if (
            window.confirm(`Are you sure you want to delete your profile?`)
        ) {
            const init = {
                method: 'DELETE'
            };

            fetch(`${base_url}/${userId}`, init)
                .then(response => {
                    if(response.status === 204) {
                        navigate('/login')
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUS(response.status));
                    }
                })
                .catch(console.log)
        }

    }


    return (
        <>
        <section>
            <div className="text-center">
                <h1>My Profile</h1>
                {console.log(userProfile)}
                {console.log(userProfile.userReviews)}
                <h1>
                    {`${userProfile.username}`}
                </h1>
                <h3>
                    {`${userProfile.firstName} ${userProfile.lastName}`}
                </h3>
                <h3>{`${userProfile.email}`}</h3>
                <Link className="btn btn-success mb-4" to={`/user/edit/${userProfile.userId}`}>Edit User Profile</Link>
            </div>
            <div className="container-fluid px-3 px-md-5">
                <ul>
                    {userProfile.userReviews?.filter(review => review != null).map((review, index) => (
                        <div key={index}>
                            {console.log("Review id: " + review.reviewId)}
                            <ReviewCard
                                key={review.reviewId}
                                review={review}
                                user={userProfile}
                                music={Music.from(getMusicById(review.musicId))}
                                likesCount={review.likes || 0}
                                refreshLikes={() => {
                                getLikesCounts([review.reviewId]).then((counts) =>
                                    setLikesCounts((prev) => ({ ...prev, ...counts }))
                            );
                          }}
                        />
                        </div>
                        ))}
                </ul>
            </div>
            <button className="btn btn-danger" onClick={() => handleDeleteUser(id)}>Delete Account</button>
        </section>
        </>
    );
}
