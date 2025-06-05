import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

const DEFAULT_USER = {
  username: "",
  firstName: "",
  lastName: "",
  email: "",
  phone: "",
};

export default function UserProfileForm() {
  const [userProfile, setUserProfile] = useState(DEFAULT_USER);
  const [errors, setErrors] = useState([]);
  const { userObject: activeUser } = useAuth();

  const base_url = "http://localhost:8080/api/user";
  const navigate = useNavigate();
  const id = activeUser?.userId;

  useEffect(() => {
    if (id) {
      fetch(`${base_url}/${id}`)
        .then((response) =>
          response.status === 200
            ? response.json()
            : Promise.reject(`Unexpected Status Code: ${response.status}`)
        )
        .then(setUserProfile)
        .catch(console.log);
    }
  }, [id]);

  const handleChange = (e) => {
    setUserProfile((prev) => ({
      ...prev,
      [e.target.name]: e.target.value,
    }));
  };

  const handleFormSubmit = (e) => {
    e.preventDefault();

    // add userId for update
    const updatedProfile = { ...userProfile, userId: id };

    const init = {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(updatedProfile),
    };

    fetch(`${base_url}/${id}`, init)
      .then((response) => {
        if (response.status === 204) return null;
        if (response.status === 400) return response.json();
        return Promise.reject(`Unexpected Status Code: ${response.status}`);
      })
      .then((data) => {
        if (!data) {
          navigate(`/user/${id}`);
        } else {
          setErrors(data);
        }
      })
      .catch(console.log);
  };

  return (
    <div className="user-container">
      <div className="user-card">
        <h2>Update Profile</h2>

        {errors.length > 0 && (
          <div className="error-alert">
            <p>The Following Errors Occurred:</p>
            <ul>
              {errors.map((error) => (
                <li key={error}>{error}</li>
              ))}
            </ul>
          </div>
        )}

        <form onSubmit={handleFormSubmit} noValidate>
          {[
            { label: "First Name", name: "firstName", type: "text" },
            { label: "Last Name", name: "lastName", type: "text" },
            { label: "Username", name: "username", type: "text" },
            { label: "Email", name: "email", type: "email" },
            { label: "Phone", name: "phone", type: "tel" },
          ].map(({ label, name, type }) => (
            <fieldset className="mb-3" key={name}>
              <label htmlFor={name}>{label}</label>
              <input
                id={name}
                name={name}
                type={type}
                className="form-control"
                value={userProfile[name] || ""}
                onChange={handleChange}
                placeholder={`Enter ${label.toLowerCase()}`}
              />
            </fieldset>
          ))}

          <div className="text-center mt-4">
            <button type="submit" className="btn btn-success">
              Update User Profile
            </button>
            <Link to={`/user/${id}`} className="btn btn-danger">
              Cancel
            </Link>
          </div>
        </form>
      </div>
    </div>
  );
}
