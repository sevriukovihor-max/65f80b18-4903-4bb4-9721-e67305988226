-- Initialize weather_sensor database schema

-- Create sensor table
CREATE TABLE IF NOT EXISTS public.sensor (
    guid VARCHAR(255) UNIQUE NOT NULL PRIMARY KEY,
    country VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL
);

-- Create sensor_metrics table
CREATE TABLE IF NOT EXISTS public.sensor_metrics (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    temperature DOUBLE PRECISION,
    humidity DOUBLE PRECISION,
    recorded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sensor_id VARCHAR(255) NOT NULL,
    FOREIGN KEY (sensor_id) REFERENCES sensor(guid)
);

-- Sample data (optional - remove if not needed)
INSERT INTO public.sensor (guid, country, city) VALUES ('2298c430-6d42-4217-a00d-584762e54737', 'Ukraine', 'Kyiv');
INSERT INTO public.sensor (guid, country, city) VALUES ('f7a18016-090c-4389-9134-86a074061803', 'Ukraine', 'Lviv');
INSERT INTO public.sensor_metrics (temperature, humidity, sensor_id, recorded_at) VALUES (22.5, 65.0, '2298c430-6d42-4217-a00d-584762e54737', CURRENT_TIMESTAMP - INTERVAL '2 days');
INSERT INTO public.sensor_metrics (temperature, humidity, sensor_id, recorded_at) VALUES (23.1, 63.5, '2298c430-6d42-4217-a00d-584762e54737', CURRENT_TIMESTAMP - INTERVAL '1 day');
INSERT INTO public.sensor_metrics (temperature, humidity, sensor_id, recorded_at) VALUES (24.0, 60.0, '2298c430-6d42-4217-a00d-584762e54737', CURRENT_TIMESTAMP);
INSERT INTO public.sensor_metrics (temperature, humidity, sensor_id, recorded_at) VALUES (18.3, 72.5, 'f7a18016-090c-4389-9134-86a074061803', CURRENT_TIMESTAMP - INTERVAL '1 day');
INSERT INTO public.sensor_metrics (temperature, humidity, sensor_id, recorded_at) VALUES (19.5, 70.0, 'f7a18016-090c-4389-9134-86a074061803', CURRENT_TIMESTAMP);
