CREATE TABLE IF NOT EXISTS store.categories(
    id smallint generated always as identity primary key,
    name varchar(255)
);


CREATE TABLE IF NOT EXISTS store.products(
    id BIGINT  generated always as identity PRIMARY KEY,
    name varchar(255),
    price DECIMAL(10,2),
    category_id smallint,
    FOREIGN KEY (category_id) REFERENCES store.categories(id)
);