import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import ReviewCardList from "./ReviewCardList";
import ReviewCard from "./ReviewCard";
import { getUserById, getLikesCounts, getMusicById, getMusicsByIds } from "../api/backendApi";
import Card from "./Card";
import Music from "../api/Music";

export default function UserProfilePage() {
    const navigate = useNavigate();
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
    const [reviews, setReviews] = useState([]);
    const [musics, setMusics] = useState([]);

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    const id = 1;

    //render user data on mount
    useEffect(() => {
            getUserById(id)
                .then(data => {
                    setUserProfile(data)
                    setReviews(data.userReviews)
                })
                .catch(console.log)

    }, []);

    // render musics when user data is available
    useEffect(() => {
        const musicIds = [...new Set(reviews.map((r) => r.musicId))];
        getMusicsByIds(musicIds)
            .then((musics) => {
                const musicById = {};
                musics.forEach((music) => {
                    musicById[music.musicId] = Music.from(music);
                })
                setMusics(musicById);
            });
    }, [reviews]);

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
                {userProfile.phone && <h3>{userProfile.phone}</h3>}
                <Link className="btn btn-success mb-4" to={`/user/edit/${userProfile.userId}`}>Edit User Profile</Link>
            </div>
            <div className="card">
                <ul>
                    {userProfile.userReviews?.filter(review => review != null).map((review, index) => (
                        <div key={index}>
                            {console.log(review)}
                            {console.log(Music.from(getMusicById(review.musicId)))}
                            {console.log(getMusicById(review.musicId))}

                            <ReviewCard
                                key={review.reviewId}
                                review={review}
                                user={userProfile}
                                // music={Music.from(getMusicById(review.musicId))}
                                music={musics[review.musicId]}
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