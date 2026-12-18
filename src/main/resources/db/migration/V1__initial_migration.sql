CREATE SCHEMA IF NOT EXISTS store;

CREATE TABLE IF NOT EXISTS store.users (
    id       bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name     varchar(255) NOT NULL,
    email    varchar(255) NOT NULL,
    password varchar(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS store.address (
    id       bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    street   varchar(255) NOT NULL,
    city     varchar(255) NOT NULL,
    zip      varchar(255) NOT NULL,
    user_id  bigint NOT NULL,

    CONSTRAINT fk_address_user
    FOREIGN KEY (user_id)
    REFERENCES store.users(id)
    );