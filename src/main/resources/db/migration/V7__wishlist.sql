CREATE TABLE IF NOT EXISTS store.wishlist(
    user_id BIGINT not null ,
    product_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, product_id),
    FOREIGN KEY (user_id) REFERENCES store.users(id),
    FOREIGN KEY (product_id) REFERENCES store.products(id)
);