import { spotifyApiUrl } from "./spotifyApi";

export default class Music {
    title;
    artist;
    album;
    track;
    genre;
    releaseDate;
    spotifyUri;
    image;

    getType() {
        if (!this.album) {
            return "artist";
        }
        else if (this.title === this.album) {
            return "album";
        }
        else {
            return "track";
        }
    }

    static typeOfMusic(music) {
        if (music.uri) {
            return music.uri.split(":")[1];
        }
        return music.spotifyUri.split(":")[1];
    }


    static getEndpoint(uri) {
        if (!uri || typeof uri !== "string" || !uri.includes(":")) {
            console.error("Invalid Spotify URI passed to getEndpoint:", uri);
            return null;
        }

        const uriComponents = uri.split(":");
        const type = uriComponents[1];
        const id = uriComponents[2];
        return `${spotifyApiUrl}/${type}s/${id}`;
    }

    /* SpotifyResponseItem-or-BackendModel to FrontendModel Converters */
    static from(music) {
        // Is Spotify Response Object
        if (music.uri) {
            const type = Music.typeOfMusic(music);
            switch (type) {
                case "artist":
                    return Music.artistToMusic(music);
                case "album":
                    return Music.albumToMusic(music);
                case "track":
                    return Music.trackToMusic(music);
                default:
                    return null;
            }
        }

        // Is backend model object
        else {
            return this.backendModelToFrontendModel(music);
        }
    }

    static backendModelToFrontendModel(music) {
        const m = new Music();
        m.title = music.title;
        m.artist = music.artist;
        m.album = music.album;
        m.genre = music.genre;
        m.releaseDate = music.releaseDate;
        m.spotifyUri = music.spotifyUri;
        return m;

    }

    static albumToMusic(album) {
        const musicImage = album.images.find(img => img.height === 300);

        const m = new Music();
        m.title = album.name;
        m.artist = album.artists[0].name;
        m.album = album.name;
        m.genre = "Unknown";
        m.releaseDate = album.release_date;
        m.spotifyUri = album.uri;
        m.image = musicImage ? musicImage : undefined;
        return m;
    }

    static artistToMusic(artist) {
        const musicImage = artist.images.find(img => img.height === 300);

        const m = new Music();
        m.title = artist.name;
        m.artist = artist.name;
        m.genre = "Unknown";
        m.releaseDate = JSON.stringify(Date.now());
        m.spotifyUri = artist.uri;
        m.image = musicImage ? musicImage : undefined;
        return m;
    }

    static trackToMusic(track) {
        const musicImage = track.album ? track.album.images.find(img => img.height === 300) : undefined;

        const m = new Music();
        m.title = track.name;
        m.artist = track.artists[0].name;
        m.album = track.album.name;
        m.genre = "Unknown";
        m.releaseDate = track.album.release_date;
        m.spotifyUri = track.uri;
        m.image = musicImage ? musicImage : undefined;
        return m;
    }
}