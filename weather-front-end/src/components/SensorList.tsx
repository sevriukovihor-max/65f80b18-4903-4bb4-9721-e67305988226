import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';

interface Sensor {
    guid: string;
    city: string;
    country: string;
}

const SensorList = () => {
    const [sensors, setSensors] = useState<Sensor[]>([]);
    const navigate = useNavigate();

    useEffect(() => {
        fetch('http://localhost:8091/sensor/all')
            .then(res => res.json())
            .then(data => setSensors(data));
    }, []);

    return (
        <div>
            <h1>Sensors</h1>
            <table border={1}>
                <thead>
                <tr>
                    <th>GUID</th>
                    <th>Location</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                {sensors.map(s => (
                    <tr key={s.guid}>
                        <td>{s.guid}</td>
                        <td>{s.city}, {s.country}</td>
                        <td>
                            <button onClick={() => navigate(`/sensor/${s.guid}`)}>
                                View Metrics
                            </button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
};

export default SensorList;
