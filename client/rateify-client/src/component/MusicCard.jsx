import { useEffect, useState } from "react";
import { getSpotifyImage } from "../api/spotifyApi";

export default function MusicCard({music}) {
    const [imgHref, setImgHref] = useState("");

    useEffect(() => {
        getSpotifyImage(music.spotifyUri)
            .then(img => { 
                setImgHref(img.url); 
            })
            .catch(console.log);
    }, [music]);


    return (
        <div>
            {imgHref && <img src={imgHref} />}
            <span>
                <h1>{music.title}</h1>
                {music.getType() === "track" && <h2>{music.album}</h2>}
                {music.getType() !== "artist" && <h2>{music.artist}</h2>}
                <p>{music.message}</p>
            </span>
        </div>
    );
}