TRUNCATE TABLE employee RESTART IDENTITY CASCADE;

INSERT INTO employee (name, email, phone_number, password, age)
VALUES
('Rama Krishna', 'ramakrishna@wipro.com', '9876543210', 'password123', 30),
('Sita Devi', 'sitadevi@wipro.com', '9876501234', 'password456', 28),
('John Doe', 'johndoe@wipro.com', '9876512345', 'password789', 35);
