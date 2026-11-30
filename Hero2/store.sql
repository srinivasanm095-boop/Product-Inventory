create database store_db;
use store_db;

create table products (
    product_id int primary key,
    product_name varchar(100),
    category varchar(50),
    price double,
    stock_quantity int
);

insert into products values (201, 'Laptop', 'Electronics', 55000, 10);

select * from products where price > 1000;

update products
set stock_quantity = 25
where product_id = 201;
