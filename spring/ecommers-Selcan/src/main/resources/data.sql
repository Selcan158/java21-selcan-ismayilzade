INSERT INTO products 
(name, price, quantity, user_id) 
VALUES
('Papaq', 10.0, 50, NULL),
('Kofta', 30.0, 200, NULL),
('Ayaqqabı', 45.0, 120, NULL),
('Cins Şalvar', 35.0, 80, NULL),
('Əlcək', 8.0, 250, NULL),
('Corab', 5.0, 500, NULL);


INSERT INTO users 
(username, password, enabled, type) 
VALUES
('admin', '$2a$12$2qOj3mLQK5m33A9Ck3t7lODvBvP1m3h9xk4qgqXJtK3xk0aMJxEfa', 1, 'ADMIN'),    
('customer', '$2a$12$k8Q8y8gk7qk9wqj2xY7D3uVdB4vYdH1e2m5uQd3m2f9iQZ6Rr7zfm', 1, 'CUSTOMER'); 


INSERT INTO authorities 
(username, authority) 
VALUES
('admin', 'ROLE_ADD_PRODUCT'),
('admin', 'ROLE_UPDATE_PRODUCT'),
('admin', 'ROLE_GET_PRODUCT_LIST'),
('admin', 'ROLE_GET_PRODUCT'),
('admin', 'ROLE_DELETE_PRODUCT'),
('admin', 'ROLE_SEARCH_PRODUCT'),
('admin', 'ROLE_VIEW_ORDERS'),
('admin', 'ROLE_MANAGE_CUSTOMERS'),

('customer', 'ROLE_GET_PRODUCT_LIST'),
('customer', 'ROLE_GET_PRODUCT'),
('customer', 'ROLE_SEARCH_PRODUCT'),
('customer', 'ROLE_ADD_TO_BASKET'),
('customer', 'ROLE_MAKE_ORDER'),
('customer', 'ROLE_VIEW_OWN_ORDERS');
