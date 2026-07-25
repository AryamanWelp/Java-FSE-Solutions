import React from 'react';

function App() {
    const ItemName = {
        Name: "DBS",
        Rent: 50000,
        Address: "Chennai"
    };

    let colors = [];
    if (ItemName.Rent <= 60000) {
        colors.push('red');
    } else {
        colors.push('green');
    }

    const jsxatt = <img src="https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=300&q=80" width="25%" height="25%" alt="Office Space" />;

    return (
        <div style={{margin: '50px'}}>
            <h1>Office Space , at Affordable Range</h1>
            {jsxatt}
            <h2>Name: {ItemName.Name}</h2>
            <h3 style={{color: colors[0]}}>Rent: Rs. {ItemName.Rent}</h3>
            <h4>Address: {ItemName.Address}</h4>
        </div>
    );
}

export default App;
