export default function Errors({errors}) {
    // NOTE: React passes all props as a single "props" object parameter, where each
                // prop is an attribute. Destructuring in the param signature helps us 
                // keep our component code clean
    return (
        <div className="alert alert-danger">
            <p>The following errors were found:</p>
            <ul>
                {errors.map(error => {
                    return <li key={error}>{error}</li>
                })}
            </ul>
        </div>
);
}