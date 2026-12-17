CREATE TABLE tbl_users (
    id BINARY(16) NOT NULL,
    username VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    deleted_at TIMESTAMP(6),
    version BIGINT,
    PRIMARY KEY (id)
);
