const spotifyApiUrl = "https://api.spotify.com/v1/";

function buildQueryUrl(criteria) {
    const queryUrl  = new URL(`${spotifyApiUrl}/search`);
    const types = ["artist", "album", "track"];

    queryUrl.searchParams.append("q", criteria);
    queryUrl.searchParams.append("type", types.join(","));

    return queryUrl;
}

function rejectSpotifyErrorResponse(response) {
    return Promise.reject(`Response Status ${response.status}: ${response.message}`);
}

function rejectUnexpectedStatusCode(status) {
    return Promise.reject(`Unexpected Response Status: ${status}`);
}

export function searchForMusic(criteria) {
    const queryUrl  = buildQueryUrl(criteria);
    return fetch(queryUrl)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if ([401, 403, 429].includes(response.status)) {
                return rejectSpotifyErrorResponse(response);
            }
            else {
                return rejectUnexpectedStatusCode(response.status);
            }
        })
        // .then(data => {
        //     for (const item of data.items) {
        //         // Cast into Music objects
        //     }
        // })
        // .catch(console.log);
}