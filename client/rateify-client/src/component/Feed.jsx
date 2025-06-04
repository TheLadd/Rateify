import { useEffect, useState } from "react";
import { getAllReviews, getUsersByIds } from "../api/backendApi.js";

export default function Feed() {
    const [reviews, setReviews] = useState([]);
    const [users, setUsers] = useState({});

    useEffect(() => {
        getAllReviews()
            .then(setReviews)
            .catch(console.log);
    }, []);

    useEffect(() => {
        const userIds = reviews.map(review => review.userId) 
        getUsersByIds(userIds)
            .then(users => {
                const userById = {}
                users.forEach(user => {
                    userById[user.userId] = user;
                })
                setUsers(userById);
            })
    }, [reviews]);

    return (
        <ul>
            {reviews.map(review => ( 
                <li key={review.reviewId}>
                    {/* Conditionally rendering this because reviews can load before users; at which point `users` would not be populated */}
                    {/* Maybe conditionally render the <li> based on presence of users[review.userId]? */}
                    <h2>{users[review.userId] && users[review.userId].username}</h2>
                    <div>
                       <div>{/* Music Card */}</div>
                        <p>{review.message}</p>
                    </div>
                    <div>
                        {/* Need to figure out how to check if activeUser has liked this post */}
                        <button>Like</button>
                        <button>Options</button>
                    </div>
                </li>
            ))}
        </ul>
    );
}