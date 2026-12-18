CREATE TABLE IF NOT EXISTS store.tags(
                            id bigint generated always as identity PRIMARY KEY,
                            name varchar(255) not null
);

CREATE TABLE IF NOT EXISTS store.user_tags(
                            user_id bigint not null,
                            tag_id bigint not null,
                            PRIMARY KEY (user_id, tag_id),
                            FOREIGN KEY (user_id) REFERENCES store.users(id),
                            FOREIGN KEY (tag_id) REFERENCES store.tags(id)
);