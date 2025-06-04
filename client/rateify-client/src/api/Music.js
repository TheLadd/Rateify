export default class Music {
    title;
    artist;
    album;
    track;
    genre;
    releaseDate;
    spotifyUri;
    image;

    constructor(spotifyResponseObject) {
        switch(spotifyResponseObject.type) {
            case "artist":
                this.artistToMusic(spotifyResponseObject);
                break;
            case "album":
                this.albumToMusic(spotifyResponseObject);
                break;
            case "track":
                this.trackToMusic(spotifyResponseObject);
        }
    }

    /* SpotifyResponseItem-to-BackendModel Converters */
    albumToMusic(album) {
        const musicImage = album.images.find(img => img.height === 300);

        this.title = album.name;
        this.artist = album.artists[0].name;
        this.album = album.name;
        this.genre = "Unknown";
        this.releaseDate = album.release_date;
        this.spotifyUri = album.uri;
        this.image = musicImage ? musicImage : undefined;
    }

    artistToMusic(artist) {
        const musicImage = artist.images.find(img => img.height === 300);

        this.title = artist.name;
        this.artist = artist.name;
        this.genre = "Unknown";
        this.releaseDate = JSON.stringify(Date.now());
        this.spotifyUri = artist.uri;
        this.image = musicImage ? musicImage : undefined;
    }

    trackToMusic(track) {
        const musicImage = track.album.images.find(img => img.height === 300);

        this.title =  track.name;
        this.artist = track.artists[0].name;
        this.album = track.album.name;
        this.track = track.name;
        this.genre = "Unknown";
        this.releaseDate = track.album.release_date;
        this.spotifyUri = track.uri;
        this.image = musicImage ? musicImage : undefined;
    }
}