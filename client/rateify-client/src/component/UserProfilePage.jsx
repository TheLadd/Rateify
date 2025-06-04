import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import ReviewCardList from "./ReviewCardList";

function UserProfilePage() {

    //set state
    const [userProfile, setUserProfile] = useState();
    //base url
    const base_url = "http://localhost:8080/api/user";

    const UNEXPECTED_STATUC = (statusCode) => {
        return `Unexpected Status Code: ${statusCode}`;
    }

    const navigate = useNavigate();

    const { id } = useParams(); //get id of current user

    //render user data on mount
    useEffect(() => {
        if(id) {
            fetch(`${base_url}/${id}`)
                .then(response => {
                    if(response.status === 200) {
                        return response.json();
                    }
                    else {
                        return Promise.reject(UNEXPECTED_STATUC(response.status));
                    }
                })
                .then(data => {
                    setUserProfile(data);
                })
                .catch(console.log)
        } 
    }, [id]);


    //

    return (
        <>
        <section>
            <div className="text-center">
                <h2>
                    {`${userProfile.username}`}
                </h2>
                <h3>
                    {`${userProfile.firstname} ${userProfile.lastname}
                     ${userProfile.email}`}
                </h3>
            </div>
            <div className="container">
                {ReviewCardList}
            </div>
        </section>
        </>
    )
}

export default UserProfilePage;