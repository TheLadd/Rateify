import { useEffect, useState } from "react";
import { getSpotifyImage } from "../api/spotifyApi";
import { Link } from "react-router-dom";

export default function MusicCard({music}) {
    const [imgSrc, setImgSrc] = useState("");

    useEffect(() => {
        getSpotifyImage(music.spotifyUri)
            .then(img => { 
                if (img) {
                    setImgSrc(img.url); 
                }
            })
            .catch(console.log);
    }, [music]);

    const defaultImgSrc = "https://researchictafrica.net/wp-content/uploads/2016/10/default-profile-pic.jpg";

    return (
        <div className="border mb-2">
            {<img className="img-fluid" src={imgSrc ? imgSrc : defaultImgSrc} />}
            <span> 
                <h3 className="mt-2">{music.title}</h3>
                {music.getType() === "track" && <h4>{music.album}</h4>}
                {music.getType() !== "artist" && <h4>{music.artist}</h4>}
            </span>
            <Link to="/review/form" state={music}>
                Write Review
            </Link>
        </div>
    );
}