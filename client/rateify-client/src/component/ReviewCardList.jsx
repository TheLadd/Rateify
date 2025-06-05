import { Card } from "react-bootstrap";

export default function ReviewCardList({data}) {


    return (
        <>
        <div className="card-list">
            {data.map((review) => (
            <Card key={review.reviewId} review={review} description={review.message} />
            ))}
        </div>
        </>
    )
}