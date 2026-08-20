-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Create doctors table
CREATE TABLE IF NOT EXISTS doctors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    full_name VARCHAR(255),
    gender VARCHAR(50),
    phone VARCHAR(50),
    specialty VARCHAR(255),
    fee DOUBLE,
    profile_image VARCHAR(255),
    credentials VARCHAR(500),
    email VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
