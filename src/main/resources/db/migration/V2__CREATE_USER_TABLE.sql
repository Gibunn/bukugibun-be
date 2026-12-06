CREATE TABLE USERS (
    id          UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    username    VARCHAR(255) NOT NULL UNIQUE,
    email       VARCHAR(255) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL
)