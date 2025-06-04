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

export function postReview(review) {
    const init = {
        method: 'POST',
        headers: {
            "Content-type": "application/json"
        },
        body: JSON.stringify(review)
    };

    return fetch(reviewEndpoint)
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

    return fetch(`${reviewEndpoint}/${review.id}`)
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
    }

    return fetch(`${reviewEndpoint}/${reviewId}`)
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
export function getAllUsers() {}

export function getUserById(userId) {}

export function postUser(user) {}

export function putUser(user) {}

export function deleteUser(user) {}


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
