INSERT INTO store_orders (id, total_amount, discount_amount, final_amount)
VALUES (1, 1000000, 0, 1000000);

INSERT INTO store_orders (id, total_amount, discount_amount, final_amount)
VALUES (2, 500000, 0, 500000);

INSERT INTO promotions (id, code, discount_percent, is_active)
VALUES (1, 'SALE10', 10, true);

INSERT INTO promotions (id, code, discount_percent, is_active)
VALUES (2, 'OFF50', 50, false);

ALTER TABLE store_orders ALTER COLUMN id RESTART WITH 100;
ALTER TABLE promotions ALTER COLUMN id RESTART WITH 100;
