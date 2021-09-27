DELETE FROM user;
DELETE FROM t_stock;
DELETE FROM t_order;

INSERT INTO user (id, name, age, email) VALUES
(1, 'Jone', 18, 'test1@baomidou.com'),
(2, 'Jack', 20, 'test2@baomidou.com'),
(3, 'Tom', 28, 'test3@baomidou.com'),
(4, 'Sandy', 21, 'test4@baomidou.com'),
(5, 'Billie', 24, 'test5@baomidou.com'),
(6, 'Mok', 24, 'mok5@baomidou.com');

INSERT INTO t_stock (id, name, num) VALUES
(1001, 'IPHONE13', 10);