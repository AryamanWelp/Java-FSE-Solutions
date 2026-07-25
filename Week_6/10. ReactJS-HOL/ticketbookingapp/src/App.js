import React, { useState } from 'react';

function UserGreeting() {
    return <h2>Welcome back</h2>;
}

function GuestGreeting() {
    return <h2>Please sign up.</h2>;
}

function Greeting(props) {
    const isLoggedIn = props.isLoggedIn;
    if (isLoggedIn) {
        return <UserGreeting />;
    }
    return <GuestGreeting />;
}

function LoginButton(props) {
    return (
        <button onClick={props.onClick}>
            Login
        </button>
    );
}

function LogoutButton(props) {
    return (
        <button onClick={props.onClick}>
            Logout
        </button>
    );
}

function App() {
    const [isLoggedIn, setIsLoggedIn] = useState(false);

    const handleLoginClick = () => {
        setIsLoggedIn(true);
    };

    const handleLogoutClick = () => {
        setIsLoggedIn(false);
    };

    return (
        <div style={{ margin: '50px', textAlign: 'center' }}>
            <Greeting isLoggedIn={isLoggedIn} />
            {isLoggedIn ? (
                <LogoutButton onClick={handleLogoutClick} />
            ) : (
                <LoginButton onClick={handleLoginClick} />
            )}
        </div>
    );
}

export default App;
