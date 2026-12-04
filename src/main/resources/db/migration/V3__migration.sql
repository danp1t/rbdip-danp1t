ALTER TABLE customers ADD COLUMN first_name VARCHAR(255);
ALTER TABLE customers ADD COLUMN last_name  VARCHAR(255);

UPDATE customers
SET first_name = split_part(customer_full_name, ' ', 1),
    last_name  = nullif(substring(customer_full_name from position(' ' in customer_full_name) + 1), '')
WHERE first_name IS NULL;
