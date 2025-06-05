function Card({review}) {
    return (
        <>
        <div className="card">
            <h1>{review?.message}</h1>
        </div>
        </>
    )
}

export default Card;