import MusicCard from "./MusicCard";

export default function ReviewCard({review, user, music}) {
    return (
        <li key={review.reviewId}>
            <h2>{user && user.username}</h2>
            <div>
                <div>{music && <MusicCard music={music}/>}</div>
                <p>{review.message}</p>
            </div>
            <div>
                {/* Need to figure out how to check if activeUser has liked this post */}
                <button>Likes: {review.likes}</button>
                {false && <button>Options</button>}
            </div>
        </li>
    );
}