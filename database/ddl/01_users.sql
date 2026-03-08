-- Twitter User Service - DDL
-- Database: twitter_users

CREATE DATABASE IF NOT EXISTS twitter_users;
USE twitter_users;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    username VARCHAR(255) UNIQUE,
    profile_picture_url VARCHAR(512),
    cover_photo_url VARCHAR(512),
    bio VARCHAR(160),
    location VARCHAR(255),
    website VARCHAR(512),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_username (username),
    INDEX idx_first_name (first_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
