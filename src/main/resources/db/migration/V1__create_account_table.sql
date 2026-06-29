CREATE TABLE account (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    balance DOUBLE PRECISION NOT NULL CHECK (balance >= 0),
    account_type VARCHAR(255),
    created_at TIMESTAMP,
    version BIGINT
);