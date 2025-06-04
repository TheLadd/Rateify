

export default function ReviewCardList(reviews) {


    return (
        <>
        <div className="card-list">
            {reviews.map((item, index) => (
            <Card key={index} title={`Review on ${item.postedOn}`} description={item.message} />
            ))}
        </div>
        </>
    )
}