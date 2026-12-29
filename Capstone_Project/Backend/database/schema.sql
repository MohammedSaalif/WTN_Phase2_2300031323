-- Run as a MySQL administrative user. These schemas are owned separately by services.
CREATE DATABASE IF NOT EXISTS real_auth CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_users CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_properties CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_search CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_enquiry CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_visit CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS real_notifications CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS real_auth.accounts (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(150) NOT NULL,
 email VARCHAR(180) NOT NULL UNIQUE, password_hash VARCHAR(100) NOT NULL,
 role VARCHAR(20) NOT NULL, owner_type VARCHAR(20)
);
CREATE TABLE IF NOT EXISTS real_users.profiles (
 id BIGINT PRIMARY KEY, name VARCHAR(150) NOT NULL, email VARCHAR(180) NOT NULL UNIQUE,
 role VARCHAR(20) NOT NULL, owner_type VARCHAR(20)
);
CREATE TABLE IF NOT EXISTS real_properties.properties (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, agent_id BIGINT NOT NULL, title VARCHAR(160) NOT NULL,
 description VARCHAR(2000) NOT NULL, city VARCHAR(80) NOT NULL, locality VARCHAR(100) NOT NULL,
 address VARCHAR(240) NOT NULL, lat DOUBLE, lng DOUBLE, bhk INT NOT NULL,
 type VARCHAR(20) NOT NULL, purpose VARCHAR(10) NOT NULL, price DECIMAL(15,2) NOT NULL,
 status VARCHAR(15) NOT NULL
);
CREATE TABLE IF NOT EXISTS real_properties.property_images (
 property_id BIGINT NOT NULL, filename VARCHAR(100),
 CONSTRAINT fk_property_image FOREIGN KEY(property_id) REFERENCES real_properties.properties(id)
);
CREATE TABLE IF NOT EXISTS real_properties.deal_records (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, property_id BIGINT, agent_id BIGINT,
 purpose VARCHAR(10), status VARCHAR(15), price DECIMAL(15,2), changed_at DATETIME(6)
);
CREATE TABLE IF NOT EXISTS real_search.search_listings (
 id BIGINT PRIMARY KEY, agent_id BIGINT, title VARCHAR(160), description VARCHAR(2000),
 city VARCHAR(80), locality VARCHAR(100), address VARCHAR(240), lat DOUBLE, lng DOUBLE,
 bhk INT, type VARCHAR(20), purpose VARCHAR(10), price DECIMAL(15,2), status VARCHAR(15),
 INDEX idx_search_filter (city,bhk,purpose,status,price)
);
CREATE TABLE IF NOT EXISTS real_search.search_images (
 property_id BIGINT NOT NULL, url VARCHAR(200),
 CONSTRAINT fk_search_image FOREIGN KEY(property_id) REFERENCES real_search.search_listings(id)
);
CREATE TABLE IF NOT EXISTS real_enquiry.enquiries (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, property_id BIGINT NOT NULL, customer_id BIGINT NOT NULL,
 agent_id BIGINT NOT NULL, message VARCHAR(1500) NOT NULL, status VARCHAR(20) NOT NULL,
 created_at DATETIME(6) NOT NULL,
 INDEX idx_enquiry_customer (customer_id),INDEX idx_enquiry_agent(agent_id)
);
CREATE TABLE IF NOT EXISTS real_visit.visits (
 id BIGINT AUTO_INCREMENT PRIMARY KEY, property_id BIGINT NOT NULL, customer_id BIGINT NOT NULL,
 agent_id BIGINT NOT NULL, scheduled_at DATETIME(6) NOT NULL,status VARCHAR(20) NOT NULL,
 slot_key VARCHAR(100),CONSTRAINT uq_agent_slot UNIQUE(slot_key),
 INDEX idx_visit_customer(customer_id), INDEX idx_visit_agent(agent_id)
);
CREATE TABLE IF NOT EXISTS real_notifications.notifications (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,event_id VARCHAR(50) NOT NULL,user_id BIGINT NOT NULL,
 message VARCHAR(300) NOT NULL,created_at DATETIME(6) NOT NULL,is_read BOOLEAN NOT NULL DEFAULT FALSE,
 CONSTRAINT uq_event_user UNIQUE(event_id,user_id),INDEX idx_notifications_user(user_id)
);
