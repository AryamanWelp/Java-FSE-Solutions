import React from 'react';

export const books = [
    { id: 101, bname: 'Master React', price: 670 },
    { id: 102, bname: 'Deep Dive into Angular 11', price: 800 },
    { id: 103, bname: 'Mongo Essentials', price: 450 }
];

function BookDetails({ books }) {
    return (
        <div className="st2">
            <h2>Book Details</h2>
            <ul>
                {books.map((book) => (
                    <div key={book.id}>
                        <h3>{book.bname}</h3>
                        <h4>{book.price}</h4>
                    </div>
                ))}
            </ul>
        </div>
    );
}

function BlogDetails() {
    return (
        <div className="v1">
            <h2>Blog Details</h2>
            <h3>React Learning</h3>
            <p>Stephen Biz</p>
            <p>Welcome to learning React!</p>
            <h3>Installation</h3>
            <p>Schewzdenier</p>
            <p>You can install React from npm.</p>
        </div>
    );
}

function CourseDetails() {
    return (
        <div className="mystyle1">
            <h2>Course Details</h2>
            <h3>Angular</h3>
            <p>4/5/2021</p>
            <h3>React</h3>
            <p>6/3/20201</p>
        </div>
    );
}

function App() {
    return (
        <div style={{ display: 'flex', justifyContent: 'space-around', marginTop: '50px' }}>
            <CourseDetails />
            <div style={{ borderLeft: '2px solid green', paddingLeft: '40px' }}>
                <BookDetails books={books} />
            </div>
            <div style={{ borderLeft: '2px solid green', paddingLeft: '40px' }}>
                <BlogDetails />
            </div>
        </div>
    );
}

export default App;
