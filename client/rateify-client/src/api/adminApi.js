const API_USER = "http://localhost:8080/api/user";
const API_REVIEW = "http://localhost:8080/api/review";

const authHeaders = () => ({
  "Content-Type": "application/json",
  Authorization: `Bearer ${localStorage.getItem("jwt")}`,
});

export async function getUsers() {
  const res = await fetch(API_USER, {
    method: "GET",
    headers: authHeaders(),
  });
  if (!res.ok) throw new Error("Failed to fetch users");
  return res.json();
}

export async function getReviews() {
  const res = await fetch(API_REVIEW, {
    method: "GET",
    headers: authHeaders(),
  });
  if (!res.ok) throw new Error("Failed to fetch reviews");
  return res.json();
}

export async function deleteUser(userId) {
  console.log("USER_ID" + userId);
  const res = await fetch(`${API_USER}/${userId}`, {
    method: "DELETE",
    headers: authHeaders(),
  });
  if (!res.ok) throw new Error("Delete user failed");
}

export async function deleteReview(reviewId) {
  const res = await fetch(`${API_REVIEW}/${reviewId}`, {
    method: "DELETE",
    headers: authHeaders(),
  });
  if (!res.ok) throw new Error("Delete review failed");
}
