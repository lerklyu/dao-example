INSERT INTO CUSTOMERS (name, surname, age, phone_number)
VALUES ('Alexey', 'Petrov', 28, '+79991112233'),
       ('alexey', 'Sidorov', 34, '+79994445566'),
       ('Ivan', 'Ivanov', 25, '+79997778899'),
       ('Maria', 'Smirnova', 31, '+79990001122');

INSERT INTO ORDERS (date, customer_id, product_name, amount)
VALUES (CURRENT_DATE, 1, 'Ноутбук', 1),
       (CURRENT_DATE, 1, 'Беспроводная мышь', 2),
       (CURRENT_DATE, 2, 'Механическая клавиатура', 1),
       (CURRENT_DATE, 3, 'Монитор 27"', 1),
       (CURRENT_DATE, 4, 'Наушники', 1);