import './App.css'
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import SensorList from "./components/SensorList.tsx";
import SensorDetails from "./components/SensorDetails.tsx";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<SensorList />} />
                <Route path="/sensor/:guid" element={<SensorDetails />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App
