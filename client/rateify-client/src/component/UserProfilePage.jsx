import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import ReviewCardList from "./ReviewCardList";
import ReviewCard from "./ReviewCard";
import { getUserById, getLikesCounts, getMusicById } from "../api/backendApi";
import Card from "./Card";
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
    // const [error, setError] = useState(null);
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
    useEffect(() => {
        // if(id) {
            console.log(id)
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
        // } 
    }, []);

    // useEffect(() => {
    //         // if(id) {
    //             fetch(`${base_url}`)
    //                 .then(response => {
    //                     if(response.status === 200) {
    //                         return response.json();
    //                     }
    //                     else {
    //                         return Promise.reject(UNEXPECTED_STATUS(response.status));
    //                     }
    //                 })
    //                 .then(data => {
    //                     console.log("Response: " + data)
    //                     setUsers(data)
    //                     setUserProfile(data.find(d => d.userId === id))
    //                 }
                        
    //                 )
    //                 .catch(console.log)
    //         // }
    //         // else {
    //         //     setUserProfile(DEFAULT_USER)
    //         // }
    //     }, []);


    //delete user profile
    const handleDeleteUser = (userId) => {
        // const user = users.find(u => u.userId === userId);

        if (
            window.confirm(`Are you sure you want to delete your profile?`)
        ) {
            const init = {
                method: 'DELETE'
            };

            fetch(`${base_url}/${userId}`, init)
                .then(response => {
                    if(response.status === 204) {
                        // const newUsers = users.filter(u => u.userId !== userId)
                        // setUsers(newUsers);
                        navigate('/login')
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUS(response.status));
                    }
                })
                .catch(console.log)
        }

    }

    let reviews = [];
    reviews = userProfile.userReviews;

    console.log("Extracted user data: " + reviews)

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
            <div className="card">
                <ul>
                    {userProfile.userReviews?.filter(review => review != null).map((review, index) => (
                        <div key={index}>
                            {console.log("Review id: " + review.reviewId)}
                            {/* rest of your review rendering code */}
                            {/* <Card prop={review}/> */}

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

                    {/* {[userProfile.userReviews]} */}
                    {/* {[userProfile.userReviews].map((review, index) => (
                        <div key={index}>
                            {console.log("Revied id: " + review.reviewId)}
                            reviewId:{review.reviewId}, userId: {review.userId}, musicId: {review.method}, postedOn:{review.postedOn}, message:{review.message}, likes:{review.likes}
                        </div>
                    ))} */}


                    {/* {reviews.map((re) => (<Card review={re}/>))} */}

                      {/* {reviews.map((review) => (
                        <ReviewCard
                          key={review.reviewId}
                          review={review}
                          user={userProfile}
                          music={getMusicById(review.musicId)}
                          likesCount={review.likes || 0}
                          refreshLikes={() => {
                            getLikesCounts([review.reviewId]).then((counts) =>
                              setLikesCounts((prev) => ({ ...prev, ...counts }))
                            );
                          }}
                        />
                      ))} */}
                    </ul>
            </div>
            <button className="btn btn-danger" onClick={() => handleDeleteUser(id)}>Delete Account</button>
        </section>
        </>
    );
}

// export default UserProfilePage;