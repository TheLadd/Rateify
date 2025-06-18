const backendApiUrl = "http://localhost:8080/api";

function rejectUnexpectedStatus(status) {
    return Promise.reject(`Unexpected Response Status: ${status}`);
}


// *------------------ Review ------------------* 
const reviewEndpoint =  `${backendApiUrl}/review`;
function rejectReviewNotFound(reviewId) {
        return Promise.reject(`404: Review With ID:${reviewId} Not Found`); 
}

export function getAllReviews() {
    return fetch(reviewEndpoint)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            } 
            else {
                return rejectUnexpectedStatus(response.status);
            } 
        });
}



export function getReviewById(reviewId) {
    return fetch(`${reviewEndpoint}/${reviewId}`)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if (response.status === 404) {
                return rejectReviewNotFound(reviewId); 
            } 
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
} 

export function getReviewsByIds(reviewIds) {
    getAllReviews()
        .then(reviews => {
            const identifiedReviews = reviews.filter(review => reviewIds.includes);
            return Promise.resolve(identifiedReviews);
        })
}


export function postReview(review) {
    const init = {
        method: 'POST',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(review)
    };

    return fetch(reviewEndpoint, init)
        .then(response => {
            if (response.status === 201 || response.status === 400) {
                return response.json();
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
}

export function putReview(review) {
    const init = {
        method: 'PUT',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(review)
    };

    return fetch(`${reviewEndpoint}/${review.reviewId}`, init)
        .then(response => {
            if (response.status === 204) {
                return review;
            }
            else if (response.status === 400) {
                return response.json();
            } 
            else if (response.status === 404) {
                return rejectReviewNotFound(review.id); 
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
}

export function deleteReview(reviewId) {
    const init = {
        method: 'DELETE'
    };

    return fetch(`${reviewEndpoint}/${reviewId}`, init)
        .then(response => {
            if (response.status === 204) {
                return null;
            }
            else if (response.status === 404) {
                return rejectReviewNotFound();
            } 
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
}



// *------------------ User ------------------* 
// Register User
export async function registerUser(user) {
  const response = await fetch("http://localhost:8080/api/auth/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user),
  });

  if (!response.ok) {
    throw new Error("Registration failed");
  }

  return await response.json();
}

const userEndpoint = `${backendApiUrl}/user`;
function rejectUserNotFound(userId) {
        return Promise.reject(`404: User With ID:${userId} Not Found`); 
}

export function getAllUsers() {
    return fetch(userEndpoint)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
}

export function getUserById(userId) {
    return fetch(`${userEndpoint}/${userId}`)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if (response.status === 404) {
                return rejectUserNotFound(userId);
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
}

export function getUsersByIds(userIds) {
    return getAllUsers()
        .then(users => {
            const identifiedUsers = users.filter(user => userIds.includes(user.userId));
            return Promise.resolve(identifiedUsers);
        })
}


export function postUser(user) {
    const init = {
        method: 'POST',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(user)
    };

    return fetch(userEndpoint, init)
        .then(response => {
            if (response.status === 201 || response.status === 400) {
                return response.json();
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
}

export function putUser(user) {
    const init = {
        method: 'PUT',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(user)
    };

    return fetch(`${userEndpoint}/${user.userId}`, init)
        .then(response => {
            if (response.status === 204 || response.status === 400) {
                return response.json();
            }
            else if (response.status === 404) {
                return rejectUserNotFound(user.userId);
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        });
}

export function deleteUser(userId) {
    const init = {
        method: 'DELETE'
    };

    return fetch(`${userEndpoint}/${userId}`, init)
        .then(response => {
            if (response.status === 204) {
                return null;
            }
            else if (response.status === 404) {
                return rejectUserNotFound(userId);
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
}



/* -------------------- Music -------------------- */
const musicEndpoint = `${backendApiUrl}/music`

export function getAllMusic() {
    return fetch(musicEndpoint)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
}

export function getMusicById(musicId) {
    return fetch(`${musicEndpoint}/${musicId}`)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
} 

export function getMusicBySpotifyUri(spotifyUri) {
    const encoded = encodeURIComponent(spotifyUri);
    return fetch(`${musicEndpoint}/spotify_uri/${encoded}`)
        .then(response => {
            if (response.status === 200) {
                return response.json();
            }
            else if (response.status === 404) {
                return null;
            }
            else {
                return rejectUnexpectedStatus(response.status);
            }
        })
} 

export function getMusicsByIds(musicIds) {
    return getAllMusic()
        .then(musics => {
            const identifiedMusics = musics.filter(music => musicIds.includes(music.musicId));
            return Promise.resolve(identifiedMusics);
        });
}

export function postMusic(music) {
    const init = {
        method: 'POST',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(music)
    };

    return fetch(`${musicEndpoint}`, init)
        .then(async (response) => {
            if (response.status === 201 || response.status === 400) {
                return response.json();
            } else {
                const errorText = await response.text();
                console.error("Unexpected response from postMusic:", response.status, errorText);
                throw new Error(`Unexpected status ${response.status}`);
            }
        })
        .catch(error => {
            console.error("Error in postMusic:", error);
            throw error;
        });
}


/* -------Likes ----------*/
export async function addLikeToReview(reviewId, userId) {
  console.log("Sending like for review:", reviewId, "by user:", userId);

  const payload = {
    reviewId,
    userId,
    likedOn: new Date().toISOString(),
  };

  const res = await fetch("http://localhost:8080/api/like", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });

  if (!res.ok) {
    // Try to parse error message JSON from backend
    let errorMessage = "Failed to add like";
    try {
      const errorData = await res.json();
      if (Array.isArray(errorData) && errorData.length > 0) {
        errorMessage = errorData.join(", "); // your backend sends an array of messages
      } else if (errorData.message) {
        errorMessage = errorData.message;
      }
    } catch {
      // fallback: do nothing
    }
    console.error("Like API error:", res.status, errorMessage);
    throw new Error(errorMessage);
  }

  return await res.json();
}




export async function deleteLike(reviewId, userId) {
    const response = await fetch(`${backendApiUrl}/like`, {
        method: "DELETE",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ reviewId, userId })
    });

    if (!response.ok) {
        throw new Error("Failed to unlike review");
    }
}

// Get likes count for a single review
export async function getLikesCount(reviewId) {
  const res = await fetch(`http://localhost:8080/api/like/count/${reviewId}`);

  if (!res.ok) {
    const errorText = await res.text();
    console.error("Like count API error:", res.status, errorText);
    throw new Error("Failed to get likes count");
  }

  return await res.json(); // should be an integer
}


// Get likes counts for multiple review IDs
export async function getLikesCounts(reviewIds) {
  const params = new URLSearchParams();
  reviewIds.forEach(id => params.append("reviewIds", id));
  const response = await fetch(`/api/like/counts?${params.toString()}`);
  if (!response.ok) throw new Error("Failed to get likes counts");
  return response.json(); // returns { [reviewId]: count }
}

