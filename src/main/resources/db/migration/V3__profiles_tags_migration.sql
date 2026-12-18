CREATE TABLE IF NOT EXISTS store.profile (
         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
         user_id BIGINT NOT NULL UNIQUE,
         bio TEXT NOT NULL,
         phone_number VARCHAR(15),
         date_of_birth DATE,
         loyalty_points BIGINT DEFAULT 0 CHECK (loyalty_points >= 0),

         CONSTRAINT fk_profile_user
         FOREIGN KEY (user_id)
         REFERENCES store.users(id)
);

