import { useEffect, useState } from "react";
import { getMusicsByIds, getUsersByIds } from "../api/backendApi";
import Music from "../api/Music";
import ReviewCard from "./ReviewCard";

export default function ReviewCardList({reviews}) {
    const [users, setUsers] = useState({});
    const [musics, setMusics] = useState({});

    useEffect(() => {
        const userIds = reviews.map(review => review.userId);
        getUsersByIds(userIds)
            .then(users => {
                const userById = {};
                users.forEach(user => {
                    userById[user.userId] = user;
                });
                setUsers(userById);
            });

        const musicIds = reviews.map(review => review.musicId);
        getMusicsByIds(musicIds)
            .then(identifiedMusics => {
                const musicById = {};
                identifiedMusics.forEach(music => {
                    musicById[music.musicId] = Music.from(music);
                });
                setMusics(musicById);
            });
    }, [reviews]);

    return (
        <ul>
            {reviews.map(review => ( 
                <ReviewCard key={review.reviewId} review={review} user={users[review.userId]} music={musics[review.musicId]}/>
            ))}
        </ul>
    );
}