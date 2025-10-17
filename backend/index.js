import express from 'express';
import cors from 'cors';

const app = express();

app.use(cors());
app.use(express.json());

app.get('/', (req, res) => {
    res.send('Hello World!');
});

app.post('/login', (req, res) => {
    const { username, password } = req.body;
    if( username === 'senku' && password === '1234' ){
        res.status(200).json({ message: 'Login successful' });
    }
    if(  username !== 'senku' && password !== '1234' ){
        res.status(401).json({ message: 'Invalid username or password' });
    }
});

app.listen(3000, () => console.log("I'm live on port 3000 🚀"));