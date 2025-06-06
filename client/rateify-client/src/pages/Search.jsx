import { useState } from "react";
import { getSpotifySearch } from "../api/spotifyApi";
import Music from "../api/Music";
import MusicCardList from "../component/MusicCardList";

export default function Search() {
    const DEFAULT_SEARCH_CRITERIA = "";
    const [searchCriteria, setSearchCriteria] = useState(DEFAULT_SEARCH_CRITERIA);
    const [artists, setArtists] = useState([]);
    const [albums, setAlbums] = useState([]);
    const [tracks, setTracks] = useState([]);
    const [currentCategory, setCurrentCategory] = useState(-1);

    function handleSearchCriteriaChange(event) {
        setSearchCriteria(event.target.value);
    }

    async function handleSubmit(event) {
        event.preventDefault();

        if (!searchCriteria.trim()) return;

        try {
            const result = await getSpotifySearch(searchCriteria);
            setArtists(result.artists.items.map(artist => Music.from(artist)));
            setAlbums(result.albums.items.map(album => Music.from(album)));
            setTracks(result.tracks.items.map(track => Music.from(track)));
            setCurrentCategory(0);
        } catch (error) {
            console.error(error);
        }
    }

    return (
        <div className="container py-5">
            <h2 className="home-feature-title text-center mb-4">Search Music</h2>

            <form
                onSubmit={handleSubmit}
                className="d-flex justify-content-center mb-4"
                role="search"
                aria-label="Search for songs, artists, or albums"
            >
                <input
                    type="text"
                    className="form-control form-control-lg search-input"
                    placeholder="Type song, artist, or album..."
                    value={searchCriteria}
                    onChange={handleSearchCriteriaChange}
                    aria-required="true"
                />
                <button type="submit" className="btn like-btn liked ms-3 px-4 ml-3">
                    Search
                </button>
            </form>

            {currentCategory !== -1 && (
                <div
                    id="categoryButtons"
                    className="d-flex justify-content-center mb-4 gap-3"
                    role="tablist"
                    aria-label="Music categories"
                >
                    <button
                        type="button"
                        className={`btn category-btn mr-3 ${currentCategory === 0 ? "liked" : "not-liked"
                            }`}
                        onClick={() => setCurrentCategory(0)}
                        role="tab"
                        aria-selected={currentCategory === 0}
                        tabIndex={currentCategory === 0 ? 0 : -1}
                    >
                        Artists
                    </button>
                    <button
                        type="button"
                        className={`btn category-btn mr-3 ${currentCategory === 1 ? "liked" : "not-liked"
                            }`}
                        onClick={() => setCurrentCategory(1)}
                        role="tab"
                        aria-selected={currentCategory === 1}
                        tabIndex={currentCategory === 1 ? 0 : -1}
                    >
                        Albums
                    </button>
                    <button
                        type="button"
                        className={`btn category-btn ${currentCategory === 2 ? "liked" : "not-liked"
                            }`}
                        onClick={() => setCurrentCategory(2)}
                        role="tab"
                        aria-selected={currentCategory === 2}
                        tabIndex={currentCategory === 2 ? 0 : -1}
                    >
                        Tracks
                    </button>
                </div>
            )}

            <section
                id="resultsSection"
                aria-live="polite"
                aria-relevant="additions removals"
            >
                {currentCategory === 0 && (
                    <>
                        <h3 className="home-feature-title neon-text mb-3 text-center">
                            Artists
                        </h3>
                        <div className="music-grid">
                            <MusicCardList musics={artists} />
                        </div>
                    </>
                )}
                {currentCategory === 1 && (
                    <>
                        <h3 className="home-feature-title neon-text mb-3 text-center">
                            Albums
                        </h3>
                        <div className="music-grid">
                            <MusicCardList musics={albums} />
                        </div>
                    </>
                )}
                {currentCategory === 2 && (
                    <>
                        <h3 className="home-feature-title neon-text mb-3 text-center">
                            Tracks
                        </h3>
                        <div className="music-grid">
                            <MusicCardList musics={tracks} />
                        </div>
                    </>
                )}
                {currentCategory === -1 && (
                    <p className="text-center neon-subtext">
                        Use the search above to find songs, artists, or albums to review.
                    </p>
                )}
            </section>
        </div>
    );
}
