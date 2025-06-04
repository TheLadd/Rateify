import {Buffer} from 'buffer';
import Music from './Music';

const spotifyApiUrl = "https://api.spotify.com/v1";

/* API Helper/Private Methods */
function buildQueryUrl(criteria) {
    const queryUrl  = new URL(`${spotifyApiUrl}/search`);
    const types = ["artist", "album", "track"];

    queryUrl.searchParams.append("q", criteria);
    queryUrl.searchParams.append("type", types.join(","));

    return queryUrl;
}

export function getClientCredentialsToken() {
    const client_id = process.env.REACT_APP_SPOTIFY_CLIENT_ID;
    const client_secret = process.env.REACT_APP_SPOTIFY_CLIENT_SECRET;

    const init = {
        method: 'POST',
        headers: {
            'Authorization': 'Basic ' + (new Buffer.from(client_id + ':' + client_secret).toString('base64')),
            'Content-type': 'application/x-www-form-urlencoded'
        },
    };

    const tokenUrl = new URL('https://accounts.spotify.com/api/token');
    tokenUrl.searchParams.append("grant_type", "client_credentials");



    return fetch(tokenUrl, init)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if (response.status === 400) {
                // response == spotifyAuthErrorResponse (Spotify API Docs > Concepts > API Calls)
                return Promise.reject(response);
            }
            else {
                return rejectUnexpectedStatusCode("getClientCredentialsToken", response.status);
            }
        })
        .then(data => data.access_token);
}


/* API Promise Rejections */
function rejectSpotifyErrorResponse(response) {
    return Promise.reject(`Response Status ${response.status}: ${response.message}`);
}

function rejectUnexpectedStatusCode(funcName, status) {
    return Promise.reject(`Unexpected Response Status In ${funcName}: ${status}`);
}

/* Public API Methods */
export async function searchForMusic(criteria) {
    const token = localStorage.getItem("spotifyClientCredentialsToken");
    if (!token) {
        return Promise.reject("searchForMusic() Failure: Can't access Spotify API because Client Credentials token isn't set!");
    }

    const init = {
        headers: {
            'Authorization': 'Bearer ' + token 
        }
    };

    const queryUrl  = buildQueryUrl(criteria);
    return fetch(queryUrl, init)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if ([401, 403, 429].includes(response.status)) {
                return rejectSpotifyErrorResponse(response);
            }
            else {
                return rejectUnexpectedStatusCode("searchForMusic", response.status);
            }
        })

        // Cast to a model that we understand
        .then(data => {
            const music = []
            data.albums.items.forEach(spotifyAlbumObject => {
                music.push(new Music(spotifyAlbumObject));
            })

            data.artists.items.forEach(spotifyArtistObject => {
                music.push(new Music(spotifyArtistObject));
            })       

            data.tracks.items.forEach(spotifyTrackObject => {
                music.push(new Music(spotifyTrackObject));
            })

            return music;
        })
        .catch(console.log);
}
