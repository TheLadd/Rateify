import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";



const DEFAULT_USER = {
        username: "",
        passwordHash: "",
        firstName: "",
        lastName: "",
        email: "",
        phone: ""
    };


export default function UserProfileForm() {

    //set state
    const [userProfile, setUserProfile] = useState(DEFAULT_USER);
    const [errors, setErrors] = useState([]);
    
    //current user
    // const currentUser = localStorage.getItem(user);

    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUS = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    const navigate = useNavigate();

    // const { id } = useParams(); //get id of current 
    const id = 1;


    //to render user data when editing/updating
    useEffect(() => {
        if(id) {
            fetch(`${base_url}/${id}`)
                .then(response => {
                    if(response.status === 200) {
                        return response.json();
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUS(response.status));
                    }
                })
                .then(data => {
                    setUserProfile(data);
                })
                .catch(console.log)
        }
        else {
            setUserProfile(DEFAULT_USER)
        }
    }, [id]);


    //handle changes in form
    const handleChange = (event) => {
        const profileUpdate = {...userProfile};
        profileUpdate[event.target.name] = event.target.value

        setUserProfile(profileUpdate);
    }


    //update submit form handler
    const updateUserProfile = () => {
        //retrieve user id from param
        userProfile.userId = id;

        //set up update options
        const init = {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(userProfile)
        };

        //make update call to backend api
        fetch(`${base_url}/${id}`, init)
            .then(response => {
                if(response.status === 204) {
                    return null;//no content
                }
                else if(response.status === 400) {
                    return response.json();
                }
                else {
                    return Promise.reject(UNEXPECTED_STATUS(response.status));
                }
            })
            .then(data => {
                if(!data) {
                    // navigate(`/user/${id}`);
                    navigate('/register')
                }
                else {
                    setErrors(data);
                }
            })
            .catch(console.log)

    }



    return (
        <>
        <section>
            <div className="mb-3 text-center">
                <h2>
                    {'Update Profile'}
                </h2>
            </div>

            {/* errors */}
            {errors.length > 0 && (
                <div className="alert alert-danger">
                    <p>The Following Errors Occured</p>
                    <ul>
                        {errors.map((error) => (
                            <li key={error}>{error}</li>
                        ))}
                    </ul>
                </div>
            )}


            {/* form */}
            <form onSubmit={updateUserProfile}>
                <fieldset className="form-group">
                    <label htmlFor="firstname">First Name</label>
                    <input id="firstname" name="firstname" type="text" className="form-control" value={userProfile.firstName} onChange={handleChange}></input>
                </fieldset>
                <fieldset className="form-group">
                    <label htmlFor="lastname">Last Name</label>
                    <input id="lastname" name="lastname" type="text" className="form-control" value={userProfile.lastName} onChange={handleChange}></input>
                </fieldset>
                <fieldset className="form-group">
                    <label htmlFor="username">Username</label>
                    <input id="username" name="username" type="text" className="form-control" value={userProfile.username} onChange={handleChange}></input>
                </fieldset>
                <fieldset className="form-group">
                    <label htmlFor="password">Password</label>
                    <input id="password" name="password" type="text" className="form-control" value={userProfile.passwordHash} onChange={handleChange}></input>
                </fieldset>
                <fieldset className="form-group">
                    <label htmlFor="email">Email</label>
                    <input id="email" name="email" type="text" className="form-control" value={userProfile.email} onChange={handleChange}></input>
                </fieldset>
                <fieldset className="form-group">
                    <label htmlFor="phone">Phone</label>
                    <input id="phone" name="phone" type="text" className="form-control" value={userProfile.phone} onChange={handleChange}></input>
                </fieldset>
            </form>

            {/* submit/cancel buttons */}
            <fieldset className="form-group">
                <div className="text-center">
                    <button type="submit" className="btn btn-success mr-4 mt-4">
                        {'Update User Profile'}
                    </button>
                    <Link type="button" className="btn btn-danger mt-4" to={`/user/${userProfile.userId}`}>Cancel</Link>
                </div>
            </fieldset>

        </section>
        
        </>
    )
}

// export default UserProfile;