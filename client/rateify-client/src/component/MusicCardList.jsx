import MusicCard from "./MusicCard";

export default function MusicCardList({ musics }) {
  return (
    <ul className="music-card-list">
      {musics.map(music => (
        <li key={music.musicId ?? music.spotifyUri}>
          <MusicCard music={music} />
        </li>
      ))}
    </ul>
  );
}
