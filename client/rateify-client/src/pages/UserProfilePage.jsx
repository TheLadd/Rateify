import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import ReviewCardList from "../component/ReviewCardList";
import { getUserById, getMusicsByIds } from "../api/backendApi";
import { useAuth } from "../context/AuthContext";
import Music from "../api/Music";
import ConfirmDeleteModal from "../component/ConfirmDeleteModal";

export default function UserProfilePage() {
    const navigate = useNavigate();

    const [userProfile, setUserProfile] = useState({});
    const [reviews, setReviews] = useState([]);
    const [musics, setMusics] = useState({});
    const { userObject: activeUser, setUser, setUserObject } = useAuth();
    const [confirmDelete, setConfirmDelete] = useState({ type: "", id: null });

    const base_url = "http://localhost:8080/api/user";
    const id = activeUser?.userId;

    // Reusable fetch function
    const loadUserProfile = () => {
        if (!id) return;
        getUserById(id)
            .then((data) => {
                setUserProfile(data);
                setReviews(data.userReviews || []);
            })
            .catch(console.log);
    };

    // Load user on mount or when id changes
    useEffect(() => {
        loadUserProfile();
    }, [id]);

    // Fetch musics when reviews change
    useEffect(() => {
        const musicIds = [...new Set(reviews.map((r) => r.musicId))];
        if (musicIds.length === 0) return;
        getMusicsByIds(musicIds)
            .then((musics) => {
                const musicById = {};
                musics.forEach((music) => {
                    musicById[music.musicId] = Music.from(music);
                });
                setMusics(musicById);
            })
            .catch(console.log);
    }, [reviews]);

    // Handle user delete (account)
    const handleDeleteUser = () => {
        const { id } = confirmDelete;
        fetch(`${base_url}/${id}`, { method: "DELETE" })
            .then((response) => {
                if (response.status === 204) {
                    localStorage.removeItem("jwt_token");
                    setUser(null);
                    setUserObject(null);
                    navigate("/login");
                } else {
                    return Promise.reject(`Unexpected Status Code: ${response.status}`);
                }
            })
            .catch(console.log);
        setConfirmDelete({ type: "", id: null });
    };

    // Refresh full profile after review deletion
    const handleReviewDelete = () => {
        loadUserProfile();
    };

    return (
        <section className="profile-container">
            <div className="profile-header text-center mb-4">
                <h1 className="profile-title">My Profile</h1>
                <h2 className="profile-username">@{userProfile.username}</h2>
                <p className="profile-name">{userProfile.firstName} {userProfile.lastName}</p>
                <p className="profile-email">{userProfile.email}</p>
                {userProfile.phone && userProfile.phone.trim() !== "" && (
                    <p className="profile-phone">{userProfile.phone}</p>
                )}
                <Link className="btn btn-outline-success me-2" to={`/user/edit/${userProfile.userId}`}>
                    Edit Profile
                </Link>
                <button
                    className="btn btn-outline-danger ml-3"
                    onClick={() => setConfirmDelete({ type: "user", id: id })}
                    data-bs-toggle="modal"
                    data-bs-target="#confirmModal"
                >
                    Delete Account
                </button>
            </div>

            <div className="review-section">
                <h3 className="mb-3">Your Reviews</h3>
                <ReviewCardList
                    reviews={reviews}
                    musics={musics}
                    onReviewDeleted={handleReviewDelete}
                />
            </div>

            <ConfirmDeleteModal
                id="confirmModal"
                type={confirmDelete.type}
                onConfirm={handleDeleteUser}
                onCancel={() => setConfirmDelete({ type: "", id: null })}
            />
        </section>
    );
}
