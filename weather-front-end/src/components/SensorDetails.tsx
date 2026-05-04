import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';

interface Metric {
    id: number;
    temperature: number;
    humidity: number;
    recordedAt: string;
}

const SensorDetails = () => {
    const { guid } = useParams();
    const navigate = useNavigate();
    const [metrics, setMetrics] = useState<Metric[]>([]);

    useEffect(() => {
        fetch(`http://localhost:8091/metrics/${guid}`)
            .then(res => res.json())
            .then(data => setMetrics(data));
    }, [guid]);

    return (
        <div>
            <button onClick={() => navigate('/')}>← Back to List</button>
            <h2>Metrics for Sensor: {guid}</h2>

            <table border={1}>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Temperature</th>
                    <th>Humidity</th>
                    <th>Recorded At</th>
                </tr>
                </thead>
                <tbody>
                {metrics.map(m => (
                    <tr key={m.id}>
                        <td>{m.id}</td>
                        <td>{m.temperature}°C</td>
                        <td>{m.humidity}%</td>
                        <td>{new Date(m.recordedAt).toLocaleString()}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
};

export default SensorDetails;
