import MusicCard from "./MusicCard";

export default function MusicCardList({musics}) {
    return (
        <ul>
            {musics.map(music => <MusicCard 
                key={music.musicId ? music.musicId : music.spotifyUri} 
                music={music} 
            />)}
        </ul>
    );
}