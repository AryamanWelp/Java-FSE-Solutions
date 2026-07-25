import React, { useState } from 'react';

function CurrencyConvertor() {
    const [amount, setAmount] = useState('');
    const [currency, setCurrency] = useState('');

    const handleSubmit = (e) => {
        e.preventDefault();
        const converted = parseFloat(amount) * 80; // Example static conversion rate
        alert(`Converting to: Euro Amount is ${converted}`);
    };

    return (
        <div>
            <h2 style={{color: 'green'}}>Currency Convertor!!!</h2>
            <form onSubmit={handleSubmit}>
                <div>
                    <label>Amount: </label>
                    <input 
                        type="number" 
                        value={amount} 
                        onChange={(e) => setAmount(e.target.value)} 
                    />
                </div>
                <div>
                    <label>Currency: </label>
                    <input 
                        type="text" 
                        value={currency} 
                        onChange={(e) => setCurrency(e.target.value)} 
                    />
                </div>
                <button type="submit" style={{marginTop: '10px'}}>Submit</button>
            </form>
        </div>
    );
}

function App() {
    const [counter, setCounter] = useState(5);

    const increment = () => {
        setCounter(counter + 1);
        alert("Hello! Member1");
    };

    const decrement = () => {
        setCounter(counter - 1);
    };

    const sayWelcome = (msg) => {
        alert(msg);
    };

    const handlePress = (e) => {
        alert("I was clicked");
    };

    return (
        <div style={{margin: '20px'}}>
            <p>{counter}</p>
            <button onClick={increment}>Increment</button>
            <br/>
            <button onClick={decrement}>Decrement</button>
            <br/>
            <button onClick={() => sayWelcome("welcome")}>Say welcome</button>
            <br/>
            <button onClick={handlePress}>Click on me</button>
            
            <hr />
            <CurrencyConvertor />
        </div>
    );
}

export default App;
