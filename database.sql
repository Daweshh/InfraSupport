CREATE DATABASE IF NOT EXISTS intrasupport;
USE intrasupport;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    category VARCHAR(30) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    creator_id BIGINT NOT NULL,
    assigned_to_id BIGINT NULL,
    internal_comment TEXT NULL,
    CONSTRAINT fk_ticket_creator FOREIGN KEY (creator_id) REFERENCES users(id),
    CONSTRAINT fk_ticket_assigned FOREIGN KEY (assigned_to_id) REFERENCES users(id)
);

CREATE TABLE ticket_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ticket_id BIGINT NOT NULL,
    action_type VARCHAR(40) NOT NULL,
    old_value TEXT NULL,
    new_value TEXT NULL,
    performed_by_id BIGINT NOT NULL,
    performed_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    comment TEXT NULL,
    CONSTRAINT fk_history_ticket FOREIGN KEY (ticket_id) REFERENCES tickets(id),
    CONSTRAINT fk_history_user FOREIGN KEY (performed_by_id) REFERENCES users(id)
);
