CREATE TABLE IF NOT EXISTS bookings (
    id           BIGSERIAL    PRIMARY KEY,
    guest_name   VARCHAR(255) NOT NULL,
    location     VARCHAR(255) NOT NULL,
    date_from    VARCHAR(100) NOT NULL,
    date_to      VARCHAR(100) NOT NULL,
    guest_count  INT          NOT NULL,
    amount_kgs   INT          NOT NULL,
    host_chat_id BIGINT       NOT NULL,
    status       VARCHAR(50)  NOT NULL DEFAULT 'PENDING',
    created_at   TIMESTAMP    NOT NULL DEFAULT NOW()
);
