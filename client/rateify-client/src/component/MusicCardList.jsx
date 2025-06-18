import MusicCard from "./MusicCard";

export default function MusicCardList({musics}) {
    return (
        <ul className="music-card-list">
            {musics.map(music => <MusicCard 
                key={(music.musicId && music.musicId !== -1) ? music.musicId : music.spotifyUri} 
                music={music} 
            />)}
        </ul>
    );
}
