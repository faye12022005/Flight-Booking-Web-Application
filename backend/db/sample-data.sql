-- Sample DB schema and data for Flight Booking application
-- Run in MySQL (database `flightdb` should exist or use createDatabaseIfNotExist)

-- Roles
CREATE TABLE IF NOT EXISTS roles (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL UNIQUE,
  description VARCHAR(255)
) ENGINE=InnoDB;

-- Users
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  full_name VARCHAR(200),
  phone VARCHAR(50),
  status VARCHAR(50),
  created_at DATETIME,
  updated_at DATETIME
) ENGINE=InnoDB;

-- Join table for user roles
CREATE TABLE IF NOT EXISTS user_roles (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id),
  CONSTRAINT fk_ur_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT fk_ur_role FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Airports
CREATE TABLE IF NOT EXISTS airports (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  code VARCHAR(10) NOT NULL UNIQUE,
  name VARCHAR(200),
  city VARCHAR(100),
  country VARCHAR(100),
  created_at DATETIME,
  updated_at DATETIME
) ENGINE=InnoDB;

-- Flights
CREATE TABLE IF NOT EXISTS flights (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  flight_code VARCHAR(50) NOT NULL UNIQUE,
  departure_airport_id BIGINT,
  destination_airport_id BIGINT,
  departure_time DATETIME,
  arrival_time DATETIME,
  total_seats INT,
  available_seats INT,
  price DECIMAL(12,2),
  created_at DATETIME,
  updated_at DATETIME,
  CONSTRAINT fk_f_dep FOREIGN KEY (departure_airport_id) REFERENCES airports(id) ON DELETE SET NULL,
  CONSTRAINT fk_f_dest FOREIGN KEY (destination_airport_id) REFERENCES airports(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- Bookings
CREATE TABLE IF NOT EXISTS bookings (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT,
  flight_id BIGINT,
  seat_count INT,
  total_price DECIMAL(12,2),
  status VARCHAR(50),
  booking_time DATETIME,
  CONSTRAINT fk_b_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
  CONSTRAINT fk_b_flight FOREIGN KEY (flight_id) REFERENCES flights(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- Sample data inserts
INSERT INTO roles (name, description) VALUES
('ROLE_ADMIN', 'Administrator'),
('ROLE_USER', 'Regular user')
ON DUPLICATE KEY UPDATE name = name;

INSERT INTO users (email, password, full_name, phone, status, created_at, updated_at) VALUES
('admin@example.com', 'password', 'System Admin', '0123456789', 'ACTIVE', NOW(), NOW()),
('alice@example.com', 'password', 'Alice Nguyen', '+84901234567', 'ACTIVE', NOW(), NOW()),
('bob@example.com', 'password', 'Bob Tran', '+84907654321', 'ACTIVE', NOW(), NOW())
ON DUPLICATE KEY UPDATE email = email;

-- Assign roles (lookup ids)
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u CROSS JOIN roles r WHERE u.email = 'admin@example.com' AND r.name = 'ROLE_ADMIN'
ON DUPLICATE KEY UPDATE user_id = user_id;

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u CROSS JOIN roles r WHERE u.email = 'alice@example.com' AND r.name = 'ROLE_USER'
ON DUPLICATE KEY UPDATE user_id = user_id;

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u CROSS JOIN roles r WHERE u.email = 'bob@example.com' AND r.name = 'ROLE_USER'
ON DUPLICATE KEY UPDATE user_id = user_id;

-- Airports
INSERT INTO airports (code, name, city, country, created_at, updated_at) VALUES
('HAN', 'Noi Bai International Airport', 'Hanoi', 'Vietnam', NOW(), NOW()),
('SGN', 'Tan Son Nhat International Airport', 'Ho Chi Minh City', 'Vietnam', NOW(), NOW()),
('DAD', 'Da Nang International Airport', 'Da Nang', 'Vietnam', NOW(), NOW())
ON DUPLICATE KEY UPDATE code = code;

-- Flights
INSERT INTO flights (flight_code, departure_airport_id, destination_airport_id, departure_time, arrival_time, total_seats, available_seats, price, created_at, updated_at)
SELECT 'VNA100', (SELECT id FROM airports WHERE code='HAN'), (SELECT id FROM airports WHERE code='SGN'), NOW() + INTERVAL 1 DAY, NOW() + INTERVAL 1 DAY + INTERVAL 2 HOUR, 180, 180, 120.00, NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM flights WHERE flight_code='VNA100');

INSERT INTO flights (flight_code, departure_airport_id, destination_airport_id, departure_time, arrival_time, total_seats, available_seats, price, created_at, updated_at)
SELECT 'VNA101', (SELECT id FROM airports WHERE code='SGN'), (SELECT id FROM airports WHERE code='DAD'), NOW() + INTERVAL 2 DAY, NOW() + INTERVAL 2 DAY + INTERVAL 1 HOUR, 150, 150, 90.00, NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM flights WHERE flight_code='VNA101');

-- Bookings example (Alice books 2 seats on VNA100)
INSERT INTO bookings (user_id, flight_id, seat_count, total_price, status, booking_time)
SELECT u.id, f.id, 2, f.price * 2, 'CONFIRMED', NOW()
FROM users u JOIN flights f ON f.flight_code='VNA100' WHERE u.email='alice@example.com'
AND NOT EXISTS (SELECT 1 FROM bookings b WHERE b.user_id = u.id AND b.flight_id = f.id);

-- End of sample data
