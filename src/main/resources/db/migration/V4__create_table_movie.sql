CREATE TABLE movie(
    id serial PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    release_date DATE,
    rating NUMERIC,
    create_at TIMESTAMP,
    update_at TIMESTAMP
);