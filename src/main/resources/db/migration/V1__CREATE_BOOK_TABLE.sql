CREATE TABLE BOOK (
    id              UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    author          VARCHAR(255) NOT NULL,
    totalPage       INT,
    format          VARCHAR(255) NOT NULL,
    notes           TEXT,
    progressPage    INT,
    status          VARCHAR(50)
)