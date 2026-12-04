CREATE TABLE customers (
                           id BIGSERIAL PRIMARY KEY,
                           customer_full_name VARCHAR(255) NOT NULL,
                           customer_address VARCHAR(500),
                           customer_phone VARCHAR(50)
);

ALTER TABLE orders ADD COLUMN customer_id BIGINT REFERENCES customers(id);


INSERT INTO customers (customer_full_name, customer_address, customer_phone)
SELECT DISTINCT customer_full_name, customer_address, customer_phone
FROM orders;

UPDATE orders o
SET customer_id = c.id
    FROM customers c
WHERE c.customer_full_name = o.customer_full_name
  AND coalesce(c.customer_address, '') = coalesce(o.customer_address, '')
  AND coalesce(c.customer_phone, '')   = coalesce(o.customer_phone, '');
