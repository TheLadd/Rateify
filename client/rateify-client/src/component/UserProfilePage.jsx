import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import ReviewCard from "./ReviewCard";
import {  getLikesCounts, getMusicById } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";
import Music from "../api/Music";

export default function UserProfilePage() {
  const navigate = useNavigate();

    //set state
    const [userProfile, setUserProfile] = useState({});
    const [likesCount, setLikesCounts] = useState([]);
    const { userObject: activeUser } = useAuth();

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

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

  const reviews = userProfile.userReviews?.filter((review) => review != null) || [];

  return (
    <section className="profile-container">
      <div className="profile-header text-center mb-4">
        <h1 className="profile-title">My Profile</h1>
        <h2 className="profile-username">@{userProfile.username}</h2>
        <p className="profile-name">{userProfile.firstName} {userProfile.lastName}</p>
        <p className="profile-email">{userProfile.email}</p>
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
            />
          ))}
        </div>
      </div>
    </section>
  );
}
