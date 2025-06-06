import { useEffect, useState } from "react";
import { getSpotifyImage } from "../api/spotifyApi";
import { Link } from "react-router-dom";

export default function MusicCard({ music }) {
  const [imgSrc, setImgSrc] = useState("");

  useEffect(() => {
    getSpotifyImage(music.spotifyUri)
      .then((img) => {
        if (img) {
          setImgSrc(img.url);
        }
      })
      .catch(console.log);
  }, [music]);

  const defaultImgSrc =
    "https://researchictafrica.net/wp-content/uploads/2016/10/default-profile-pic.jpg";
  
  return (
    <div className="music-card">
      <img
        className="music-card-img"
        src={imgSrc ? imgSrc : defaultImgSrc}
        alt={`${music.title} cover`}
      />
      <div className="music-card-info">
        <h3 className="music-card-title">{music.title}</h3>
        {music.getType() === "track" && <h4 className="music-card-sub">Album: {music.album}</h4>}
        {music.getType() !== "artist" && <h4 className="music-card-sub">Artist: {music.artist}</h4>}
      </div>
      <Link to="/review/form" state={music} className="btn write-review-btn">
        Write Review
      </Link>
    </div>
  );
}

