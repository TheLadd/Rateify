import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import ReviewCard from "./ReviewCard";
import { getUserById, getLikesCounts, getMusicById, getMusicsByIds } from "../api/backendApi";
// import Card from "./Card";
import { useAuth } from "../context/AuthContext";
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
    const { userObject: activeUser } = useAuth();

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    // const id = activeUser?.userId;
    const id = activeUser?.userId;

    const refreshProfile = () => {
        fetch(`${base_url}/${id}`, {
            headers: { Authorization: `Bearer ${activeUser.token}` }
        })
            .then(res => res.json())
            .then(data => {
                setUserProfile(data);
                setReviews(data.userReviews);
            })
            .catch(console.error);
    };

    //render user data on mount
    useEffect(() => {
        if (!id) return;

        getUserById(id)
            .then(data => {
                setUserProfile(data);
                setReviews(data.userReviews);
            })
            .catch(console.log);
    }, [id]);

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

    const handleDeleteUser = (userId) => {
        if (window.confirm("Are you sure you want to delete your profile?")) {
            fetch(`${base_url}/${userId}`, { method: "DELETE" })
                .then((response) => {
                    if (response.status === 204) {
                        navigate("/login");
                    } else {
                        return Promise.reject(`Unexpected Status Code: ${response.status}`);
                    }
                })
                .catch(console.log);
        }
    };


    return (
        <section className="profile-container">
            <div className="profile-header text-center mb-4">
                <h1 className="profile-title">My Profile</h1>
                <h2 className="profile-username">@{userProfile.username}</h2>
                <p className="profile-name">{userProfile.firstName} {userProfile.lastName}</p>
                <p className="profile-email">{userProfile.email}</p>
                {/* Conditionally render phone only if it exists and is not empty */}
                {userProfile.phone && userProfile.phone.trim() !== "" && (
                    <p className="profile-phone">{userProfile.phone}</p>
                )}
                <Link className="btn btn-outline-success me-2" to={`/user/edit/${userProfile.userId}`}>
                    Edit Profile
                </Link>
                <button className="btn btn-outline-danger" onClick={() => handleDeleteUser(id)}>
                    Delete Account
                </button>
            </div>

            <div className="review-section">
                <h3 className="text-light mb-3">Your Reviews</h3>
                <div className="review-grid">
                    {reviews.map((review) => (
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
                            onDelete={refreshProfile}
                        />
                    ))}
                </div>
            </div>
        </section>
    );
}
