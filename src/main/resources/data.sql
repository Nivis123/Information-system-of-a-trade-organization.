-- Очистка таблиц (порядок важен)
TRUNCATE TABLE sale_with_customer, sale, transfer, price_change, stock, supply_item, supply, order_item, purchase_order, request_from_point, employee, section, hall, trade_point, point_type, customer, product, supplier, users, roles RESTART IDENTITY CASCADE;

-- Роли
INSERT INTO roles (name) VALUES ('ROLE_ADMIN'), ('ROLE_MANAGER'), ('ROLE_SELLER'), ('ROLE_VIEWER');

-- Пользователи (пароль: 100)
INSERT INTO users (username, password, enabled) VALUES
                                                    ('admin', '100', true),
                                                    ('manager', '100', true),
                                                    ('seller1', '100', true),
                                                    ('viewer', '100', true);

-- Назначение ролей
INSERT INTO user_roles (user_id, role_id) VALUES
                                              (1,1),(1,2),(1,3),(1,4),
                                              (2,2),(2,3),(2,4),
                                              (3,3),(3,4),
                                              (4,4);

-- Типы точек
INSERT INTO point_type (name, has_customer_records) VALUES
                                                        ('Универмаг', true),
                                                        ('Магазин', true),
                                                        ('Киоск', false),
                                                        ('Лоток', false);

-- Торговые точки
INSERT INTO trade_point (name, type_id, address, size_sqm, rent_payment, utilities_payment, num_counters, num_halls, has_sections) VALUES
                                                                                                                                       ('Центральный универмаг', 1, 'ул. Ленина, 1', 5000, 100000, 50000, 20, 3, true),
                                                                                                                                       ('Продуктовый магазин "Родной"', 2, 'ул. Садовая, 10', 200, 30000, 10000, 5, 1, false),
                                                                                                                                       ('Киоск "Пресса"', 3, 'ост. Дзержинского', 5, 5000, 1000, 1, 0, false),
                                                                                                                                       ('Овощной лоток', 4, 'рынок "Привоз"', 4, 3000, 500, 0, 0, false);

-- Секции
INSERT INTO section (trade_point_id, name, floor, manager_name) VALUES
                                                                    (1, 'Одежда', 1, 'Иванова М.И.'),
                                                                    (1, 'Обувь', 1, 'Петров С.С.'),
                                                                    (1, 'Электроника', 2, 'Сидоров А.А.');

-- Залы
INSERT INTO hall (trade_point_id, name, num_sellers) VALUES
                                                         (1, 'Главный зал', 10),
                                                         (1, 'Детский мир', 5),
                                                         (1, 'Спорттовары', 4),
                                                         (2, 'Продовольственный зал', 8);

-- Сотрудники
INSERT INTO employee (full_name, position, trade_point_id, hire_date, salary) VALUES
                                                                                  ('Смирнова О.В.', 'Продавец', 1, '2023-01-10', 35000),
                                                                                  ('Кузнецов Д.П.', 'Продавец', 1, '2023-02-15', 35000),
                                                                                  ('Васильева А.С.', 'Продавец', 2, '2023-03-01', 30000),
                                                                                  ('Новикова Е.А.', 'Продавец', 3, '2023-04-20', 25000),
                                                                                  ('Морозов И.В.', 'Продавец', 4, '2023-05-05', 20000);

-- Товары
INSERT INTO product (name, category, unit) VALUES
                                               ('Хлеб белый', 'Бакалея', 'шт'),
                                               ('Молоко 1л', 'Молочные продукты', 'шт'),
                                               ('Смартфон X', 'Электроника', 'шт'),
                                               ('Джинсы', 'Одежда', 'шт'),
                                               ('Газета "Известия"', 'Печатная продукция', 'шт');

-- Поставщики
INSERT INTO supplier (name, contact_person, phone, email, address) VALUES
                                                                       ('ООО "Хлебзавод"', 'Григорьев К.Л.', '+7(123)456-78-90', 'bread@mail.ru', 'г. Москва, ул. Хлебная, 5'),
                                                                       ('ООО "Молторг"', 'Серова Е.Н.', '+7(123)456-78-91', 'milk@mail.ru', 'г. Москва, пр. Мира, 15'),
                                                                       ('ООО "ТехноГаджет"', 'Титов Р.В.', '+7(123)456-78-92', 'tech@mail.ru', 'г. Санкт-Петербург, Невский, 100'),
                                                                       ('ЗАО "Модный Стиль"', 'Костина Л.М.', '+7(123)456-78-93', 'style@mail.ru', 'г. Казань, ул. Баумана, 20'),
                                                                       ('ИП "Пресс-Дистрибуция"', 'Соколов П.А.', '+7(123)456-78-94', 'press@mail.ru', 'г. Екатеринбург, ул. Ленина, 50');

-- Заказы
INSERT INTO purchase_order (order_date, supplier_id, status) VALUES
                                                                 ('2025-01-10', 1, 'COMPLETED'),
                                                                 ('2025-01-15', 2, 'COMPLETED'),
                                                                 ('2025-02-01', 3, 'COMPLETED'),
                                                                 ('2025-02-10', 4, 'COMPLETED'),
                                                                 ('2025-02-20', 5, 'COMPLETED');

-- Order items
INSERT INTO order_item (order_id, product_id, quantity) VALUES
                                                            (1,1,1000),
                                                            (2,2,500),
                                                            (3,3,100),
                                                            (4,4,200),
                                                            (5,5,300);

-- Заявки
INSERT INTO request_from_point (trade_point_id, product_id, requested_quantity, request_date, status) VALUES
                                                                                                          (1,3,50,'2025-01-05','FULFILLED'),
                                                                                                          (2,1,200,'2025-01-08','FULFILLED'),
                                                                                                          (3,5,100,'2025-02-12','FULFILLED'),
                                                                                                          (4,2,50,'2025-02-18','FULFILLED');

-- Поставки
INSERT INTO supply (supply_date, order_id, trade_point_id) VALUES
                                                               ('2025-01-12',1,1),
                                                               ('2025-01-18',2,2),
                                                               ('2025-02-05',3,1),
                                                               ('2025-02-12',4,1),
                                                               ('2025-02-25',5,3);

-- Позиции поставок
INSERT INTO supply_item (supply_id, product_id, quantity, price_per_unit) VALUES
                                                                              (1,1,1000,25.00),
                                                                              (2,2,500,60.00),
                                                                              (3,3,100,25000.00),
                                                                              (4,4,200,1800.00),
                                                                              (5,5,300,30.00);

-- Остатки
INSERT INTO stock (trade_point_id, product_id, quantity) VALUES
                                                             (1,3,45),
                                                             (1,4,150),
                                                             (2,1,180),
                                                             (2,2,450),
                                                             (3,5,280),
                                                             (4,2,30);

-- Продажи без покупателей
INSERT INTO sale (sale_date, trade_point_id, employee_id, product_id, quantity, price_per_unit) VALUES
                                                                                                    ('2025-02-01',3,4,5,30,35.00),
                                                                                                    ('2025-02-02',3,4,5,25,35.00),
                                                                                                    ('2025-02-03',4,5,2,10,70.00),
                                                                                                    ('2025-02-04',4,5,2,15,70.00);

-- Покупатели
INSERT INTO customer (full_name, phone, email, birth_date) VALUES
                                                               ('Александров И.И.', '+7(900)111-22-33', 'alex@mail.ru', '1985-06-15'),
                                                               ('Борисова К.С.', '+7(900)111-22-34', 'borisova@mail.ru', '1990-11-02'),
                                                               ('Владимиров П.Н.', '+7(900)111-22-35', 'vlad@mail.ru', '1978-03-20'),
                                                               ('Григорьева О.В.', '+7(900)111-22-36', 'grig@mail.ru', '2000-07-10');

-- Продажи с покупателями (сначала в sale)
INSERT INTO sale (sale_date, trade_point_id, employee_id, product_id, quantity, price_per_unit) VALUES
                                                                                                    ('2025-02-05',1,1,3,1,26000.00),
                                                                                                    ('2025-02-06',1,2,4,2,1900.00),
                                                                                                    ('2025-02-07',2,3,1,5,30.00),
                                                                                                    ('2025-02-08',2,3,2,2,70.00),
                                                                                                    ('2025-02-10',1,1,3,1,25500.00);

-- Затем связь с покупателями (ID последних продаж — 5,6,7,8,9)
INSERT INTO sale_with_customer (id, customer_id) VALUES
                                                     (5,1),
                                                     (6,2),
                                                     (7,3),
                                                     (8,4),
                                                     (9,1);

-- Изменения цен
INSERT INTO price_change (product_id, trade_point_id, new_price, change_date, reason) VALUES
                                                                                          (3,1,25500.00,'2025-02-09','Акция'),
                                                                                          (2,2,70.00,'2025-02-01','Повышение закупочной цены');

-- Перемещения
INSERT INTO transfer (product_id, from_point_id, to_point_id, quantity, transfer_date, status) VALUES
    (3,1,2,5,'2025-02-11','COMPLETED');
