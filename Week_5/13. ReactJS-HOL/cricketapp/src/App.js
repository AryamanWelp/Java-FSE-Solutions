import React from 'react';

const players = [
    { name: 'Jack', score: 50 },
    { name: 'Michael', score: 70 },
    { name: 'John', score: 40 },
    { name: 'Ann', score: 61 },
    { name: 'Elisabeth', score: 61 },
    { name: 'Sachin', score: 95 },
    { name: 'Dhoni', score: 100 },
    { name: 'Virat', score: 84 },
    { name: 'Jadeja', score: 64 },
    { name: 'Raina', score: 75 },
    { name: 'Rohit', score: 80 }
];

export function ListofPlayers({ players }) {
    return (
        <div>
            <ul>
                {players.map((item, index) => (
                    <li key={index}>Mr. {item.name} <span>{item.score}</span></li>
                ))}
            </ul>
        </div>
    );
}

export function Scorebelow70({ players }) {
    let players70 = [];
    players.map((item) => {
        if (item.score <= 70) {
            players70.push(item);
        }
        return null;
    });

    return (
        <div>
            <ul>
                {players70.map((item, index) => (
                    <li key={index}>Mr. {item.name} <span>{item.score}</span></li>
                ))}
            </ul>
        </div>
    );
}

const IndianTeam = ['Sachin1', 'Dhoni2', 'Virat3', 'Rohit4', 'Yuvraj5', 'Raina6'];

export function OddPlayers([first, , third, , fifth]) {
    return (
        <div>
            <ul>
                <li>First : {first}</li>
                <li>Third : {third}</li>
                <li>Fifth : {fifth}</li>
            </ul>
        </div>
    );
}

export function EvenPlayers([, second, , fourth, , sixth]) {
    return (
        <div>
            <ul>
                <li>Second : {second}</li>
                <li>Fourth : {fourth}</li>
                <li>Sixth : {sixth}</li>
            </ul>
        </div>
    );
}

const T20Players = ['First Player', 'Second Player', 'Third Player'];
const RanjiTrophyPlayers = ['Fourth Player', 'Fifth Player', 'Sixth Player'];
export const IndianPlayersMerged = [...T20Players, ...RanjiTrophyPlayers];

export function ListofIndianPlayers({ IndianPlayers }) {
    return (
        <div>
            <ul>
                {IndianPlayers.map((item, index) => (
                    <li key={index}>Mr. {item}</li>
                ))}
            </ul>
        </div>
    );
}

function App() {
    let flag = true; // Set to true or false to see conditional rendering

    if (flag === true) {
        return (
            <div>
                <h1>List of Players</h1>
                <ListofPlayers players={players} />
                <hr />
                <h1>List of Players having Scores Less than 70</h1>
                <Scorebelow70 players={players} />
            </div>
        );
    } else {
        return (
            <div>
                <h1>Odd Players</h1>
                <OddPlayers {...IndianTeam} />
                <hr />
                <h1>Even Players</h1>
                <EvenPlayers {...IndianTeam} />
                <hr />
                <h1>List of Indian Players Merged:</h1>
                <ListofIndianPlayers IndianPlayers={IndianPlayersMerged} />
            </div>
        );
    }
}

export default App;
