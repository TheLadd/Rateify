import { useEffect, useState } from "react";
import { getMusicsByIds, getUsersByIds, getLikesCounts } from "../api/backendApi";
import Music from "../api/Music";
import ReviewCard from "./ReviewCard";

export default function ReviewCardList({ reviews }) {
  const [users, setUsers] = useState({});
  const [musics, setMusics] = useState({});
  const [likesCounts, setLikesCounts] = useState({});

  useEffect(() => {
    const userIds = [...new Set(reviews.map((r) => r.userId))];
    getUsersByIds(userIds).then((users) => {
      const userById = {};
      users.forEach((user) => {
        userById[user.userId] = user;
      });
      setUsers(userById);
    });

    const musicIds = [...new Set(reviews.map((r) => r.musicId))];
    getMusicsByIds(musicIds).then((musics) => {
      const musicById = {};
      musics.forEach((music) => {
        musicById[music.musicId] = Music.from(music);
      });
      setMusics(musicById);
    });

    const reviewIds = reviews.map((r) => r.reviewId);
    getLikesCounts(reviewIds).then(setLikesCounts);
  }, [reviews]);

  return (
    <ul>
      {reviews.map((review) => (
        <ReviewCard
          key={review.reviewId}
          review={review}
          user={users[review.userId]}
          music={musics[review.musicId]}
          likesCount={likesCounts[review.reviewId] || 0}
          refreshLikes={() => {
            getLikesCounts([review.reviewId]).then((counts) =>
              setLikesCounts((prev) => ({ ...prev, ...counts }))
            );
          }}
        />
      ))}
    </ul>
  );
}
