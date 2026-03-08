CREATE TABLE orders (
    id UUID PRIMARY KEY,
    patient_id INT,
    test_type VARCHAR(255),
    status VARCHAR(255),
    created_at TIMESTAMP,
);