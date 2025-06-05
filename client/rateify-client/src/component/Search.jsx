import { useEffect, useState } from "react";
import { getSpotifySearch } from "../api/spotifyApi";
import Music from "../api/Music";
import MusicCardList from "./MusicCardList";

export default function Search() {
    const DEFAULT_SEARCH_CRITERIA = "Lookup some music or a user";
    const [searchCriteria, setSearchCriteria] = useState(DEFAULT_SEARCH_CRITERIA);
    const [artists, setArtists] = useState([]);
    const [albums, setAlbums] = useState([]);
    const [tracks, setTracks] = useState([]);
    const [users, setUsers] = useState([]);
    const [currentCategory, setCurrentCategory] = useState(-1);

    function handleSearchCriteriaChange(event) {
        setSearchCriteria(event.target.value);
    }

    async function handleSubmit(event) {
        event.preventDefault();
        if (searchCriteria === "") {
            return;
        }
        getSpotifySearch(searchCriteria)
            .then(result => {
                const newArtists = result.artists.items.map(artist => Music.from(artist));
                setArtists(newArtists);

                const newAlbums = result.albums.items.map(album => Music.from(album));
                setAlbums(newAlbums);

                const newTracks = result.tracks.items.map(track => Music.from(track))
                setTracks(newTracks);

                // Make category buttens visible
                setCurrentCategory(0);
            })
            .catch(console.log);
    }

    return (
        <>
        <form onSubmit={handleSubmit}>
            <fieldset>
                <label htmlFor="searchCriteria"></label>
                <input 
                    type="text" 
                    id="searchCriteria"
                    name="searchCriteria"
                    value={searchCriteria}
                    onChange={handleSearchCriteriaChange}
                    required
                />
            </fieldset>
            <fieldset>
                <button type="submit">Search</button>
            </fieldset>
        </form>

        {/* Hide category buttons until a search has occurred */}
        {currentCategory !== -1 && (
            <section id="categoryButtons">
                <button onClick={() => setCurrentCategory(0)}>Artists</button>
                <button onClick={() => setCurrentCategory(1)}>Albums</button>
                <button onClick={() => setCurrentCategory(2)}>Tracks</button>
            </section>
        )}

        {currentCategory === 0 && (
            <section id="artistResults">
                <h2>Artists: </h2>
                <MusicCardList musics={artists} />
            </section>
        )}
        
        {currentCategory === 1 && (
            <section id="albumResults">
                <h2>Albums: </h2>
                <MusicCardList musics={albums} />
            </section>
        )}
        
        {currentCategory === 2 && (
            <section id="trackResults">
                <h2>Tracks: </h2>
                <MusicCardList musics={tracks} />
            </section>
        )}
        </>
    )
}