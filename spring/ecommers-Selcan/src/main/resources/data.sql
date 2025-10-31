INSERT INTO users 
(id, username, password, enabled, type) 
VALUES
(1, 'admin', '$2a$12$bmnflhlo3iSt/TRg10xfRuHaRcG2/7eKDU8WghaiTT3pdf7nVWgi6', 1, 'ADMIN'),
(2, 'customer_ali', '$2a$12$zMJh2yngLfmHZVPza.GVdOYMRZL4cDJBhwGmxwYYQTbitDfTgvJ6O', 1, 'CUSTOMER'),
(3, 'customer_lale', '$2a$12$zMJh2yngLfmHZVPza.GVdOYMRZL4cDJBhwGmxwYYQTbitDfTgvJ6O', 1, 'CUSTOMER'),
(4, 'customer_ayan', '$2a$12$zMJh2yngLfmHZVPza.GVdOYMRZL4cDJBhwGmxwYYQTbitDfTgvJ6O', 1, 'CUSTOMER');

INSERT INTO authorities 
(username, authority) 
VALUES
('admin', 'ROLE_ADD_PRODUCT'),
('admin', 'ROLE_ADMIN'),
('admin', 'ROLE_UPDATE_PRODUCT'),
('admin', 'ROLE_DELETE_PRODUCT'),
('admin', 'ROLE_GET_PRODUCT_LIST'),
('admin', 'ROLE_GET_PRODUCT'),
('admin', 'ROLE_SEARCH_PRODUCT'),
('admin', 'ROLE_VIEW_ORDERS');

INSERT INTO authorities 
(username, authority) 
VALUES
('customer_ali', 'ROLE_GET_PRODUCT'),
('customer_ali', 'ROLE_CUSTOMER'),
('customer_ali', 'ROLE_SEARCH_PRODUCT'),
('customer_ali', 'ROLE_ADD_TO_BASKET'),
('customer_ali', 'ROLE_MAKE_ORDER'),
('customer_ali', 'ROLE_VIEW_OWN_ORDERS'),

('customer_lale', 'ROLE_GET_PRODUCT'),
('customer_lale', 'ROLE_CUSTOMER'),
('customer_lale', 'ROLE_SEARCH_PRODUCT'),
('customer_lale', 'ROLE_ADD_TO_BASKET'),
('customer_lale', 'ROLE_MAKE_ORDER'),
('customer_lale', 'ROLE_VIEW_OWN_ORDERS'),

('customer_ayan', 'ROLE_GET_PRODUCT'),
('customer_ayan', 'ROLE_CUSTOMER'),
('customer_ayan', 'ROLE_SEARCH_PRODUCT'),
('customer_ayan', 'ROLE_ADD_TO_BASKET'),
('customer_ayan', 'ROLE_MAKE_ORDER'),
('customer_ayan', 'ROLE_VIEW_OWN_ORDERS');

INSERT INTO products 
(id, name, price, quantity, user_id) 
VALUES
(1, 'Papaq', 10.0, 50, 1),
(2, 'Kofta', 30.0, 200, 1),
(3, 'Ayaqqabı', 55.0, 80, 1);
