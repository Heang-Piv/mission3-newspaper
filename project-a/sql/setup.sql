-- ============================================
-- Newspaper System - PostgreSQL Setup
-- Run this ONCE before starting the applications
-- ============================================

-- 1. Create database and user
-- Run as postgres superuser:
--   sudo -u postgres psql
-- Then paste the lines below:

CREATE DATABASE newspaper_db;
CREATE USER newspaper_user WITH PASSWORD 'newspaper_pass';
GRANT ALL PRIVILEGES ON DATABASE newspaper_db TO newspaper_user;

-- Connect to the new database:
-- \c newspaper_db

-- Grant schema permissions (PostgreSQL 15+ requires this)
GRANT ALL ON SCHEMA public TO newspaper_user;

-- 2. Create tables

CREATE TABLE category (
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE admin (
    id       BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE news (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(500) NOT NULL,
    content     TEXT NOT NULL,
    category_id BIGINT REFERENCES category(id),
    created_at  TIMESTAMP DEFAULT NOW()
);

-- 3. Seed categories
INSERT INTO category (name) VALUES
    ('Politics'),
    ('Technology'),
    ('Sports'),
    ('Health'),
    ('Economy');

-- 4. Create default admin user
-- Password is: admin123  (BCrypt encoded)
INSERT INTO admin (username, password) VALUES
    ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- 5. Sample news articles
INSERT INTO news (title, content, category_id) VALUES
    ('University Launches New AI Research Program',
     'The university has announced a major new initiative in artificial intelligence research, bringing together faculty from computer science, mathematics, and philosophy departments to explore the ethical and technical frontiers of AI.',
     2),
    ('Local Football Team Wins Regional Championship',
     'In an exciting final match that went into overtime, the home team secured the regional championship trophy after a stunning comeback from two goals down.',
     3),
    ('New Health Guidelines Released for Students',
     'Campus health officials have released updated wellness guidelines encouraging students to maintain regular sleep schedules and balanced nutrition during exam periods.',
     4);

-- ============================================
-- Verify setup:
-- SELECT * FROM category;
-- SELECT * FROM admin;
-- SELECT * FROM news;
-- ============================================
