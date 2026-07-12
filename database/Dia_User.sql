CREATE TABLE Dia_User (
    id VARCHAR(30) PRIMARY KEY,
    firebase_uid VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    full_name VARCHAR(100),
    condition_type VARCHAR(30),
    diagnosis_date DATE,
    preferred_units VARCHAR(20),
    timezone VARCHAR(50),
    created_at TIMESTAMP DEFAULT now(),
    updated_at TIMESTAMP DEFAULT now()
);
