import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import ReviewCardList from "./ReviewCardList";
import ReviewCard from "./ReviewCard";
import { getUserById } from "../api/backendApi";

function UserProfilePage() {

    const DEFAULT_USER = {
        username: "",
        passwordHash: "",
        firstName: "",
        lastName: "",
        email: "",
        phone: ""
    };

    //set state
    const [userProfile, setUserProfile] = useState("");
    // const currentUser = localStorage.getItem(user);

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    const navigate = useNavigate();

    // const { id } = useParams(); //get id of current user

    const id = 1;

    //render user data on mount
    // useEffect(() => {
    //     // if(id) {
    //         console.log(id)
    //         fetch(`${base_url}/${id}`)
    //             .then(response => {
    //                 if(response.status === 200) {
    //                     return response.json();
    //                 }
    //                 else {
    //                     return Promise.reject(UNEXPECTED_STATUS(response.status));
    //                 }
    //             })
    //             .then(data => {
    //                 console.log(data)
    //                 setUserProfile(data);
    //             })
    //             .catch(console.log)
    //     // } 
    // }, []);

    useEffect(() => {
        if(id) {
            fetch(`${base_url}/${id}`)
                .then(response => {
                    if(response.status === 200) {
                        return response.json();
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUS(response.status));
                    }
                })
                .then(data => {
                    setUserProfile(data);
                })
                .catch(console.log)
        }
        else {
            setUserProfile(DEFAULT_USER)
        }
    }, [id]);


    //delete user profile
    const handleDeleteUser = (user) => {
        
        if (
            window.confirm(`Are you sure you want to delete your profile?`)
        ) {
            const init = {
                method: 'DELETE'
            };

            fetch(`${base_url}/${user.userId}`, init)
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
                <h1>
                    {`${userProfile.username}`}
                </h1>
                <h3>
                    {`${userProfile.firstName} ${userProfile.lastName}`}
                </h3>
                <h3>{`${userProfile.email}`}</h3>
                <Link className="btn btn-success mb-4" to={`/user/edit/${userProfile.userId}`}>Edit User Profile</Link>
            </div>
            <div className="container">
                {console.log(userProfile)}
                <ReviewCardList reviews={userProfile.userReviews} />

                {/* {userProfile.userReviews.map(review => <ReviewCard key={review.reviewId} review={review} user={review.userId} music={review.musicId}/>)} */}
            </div>
            <button className="btn btn-danger" onClick={() => handleDeleteUser(userProfile)}>Delete Account</button>
        </section>
        </>
    )
}

export default UserProfilePage;