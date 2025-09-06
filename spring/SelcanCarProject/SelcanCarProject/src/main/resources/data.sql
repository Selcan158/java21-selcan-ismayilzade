INSERT INTO cars 
(brand, model, price) 
VALUES
('Toyota', 'Corolla', 18500),
('BMW', 'X5', 27000);

INSERT INTO users 
(username, password, enabled) 
VALUES
('admin', '$2a$12$bmnflhlo3iSt/TRg10xfRuHaRcG2/7eKDU8WghaiTT3pdf7nVWgi6', 1),
('user',  '$2a$12$zMJh2yngLfmHZVPza.GVdOYMRZL4cDJBhwGmxwYYQTbitDfTgvJ6O', 1);

INSERT INTO authorities 
(username, authority) 
VALUES
('admin', 'ROLE_ADD_CAR'),
('admin', 'ROLE_UPDATE_CAR'),
('admin', 'ROLE_GET_CAR_LIST'),
('admin', 'ROLE_GET_CAR'),
('admin', 'ROLE_DELETE_CAR'),
('admin', 'ROLE_SEARCH_CAR'),

('user', 'ROLE_GET_CAR_LIST'),
('user', 'ROLE_GET_CAR'),
('user', 'ROLE_SEARCH_CAR'),
('user', 'ROLE_DELETE_CAR');
