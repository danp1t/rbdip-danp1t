ALTER TABLE orders      DROP COLUMN customer_full_name;
ALTER TABLE orders      DROP COLUMN customer_address;
ALTER TABLE orders      DROP COLUMN customer_phone;
ALTER TABLE customers   DROP COLUMN customer_full_name;
ALTER TABLE order_items DROP COLUMN product_name;
ALTER TABLE order_items DROP COLUMN product_price;