-- Migration: Order Confirmation & Cancellation Notification System
-- Target DB: ecommerce_auth_db (MySQL 8.0 compatible & idempotent)

SET @db = DATABASE();
SET @db = IFNULL(@db, 'ecommerce_auth_db');

-- 1. Add WhatsApp transactional & marketing preference columns to users
SET @s1 = (SELECT IF(
    (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'users' AND COLUMN_NAME = 'whatsapp_order_updates_opt_in') = 0,
    'ALTER TABLE ecommerce_auth_db.users ADD COLUMN whatsapp_order_updates_opt_in TINYINT(1) NOT NULL DEFAULT 1',
    'SELECT 1'
));
PREPARE stmt1 FROM @s1; EXECUTE stmt1; DEALLOCATE PREPARE stmt1;

SET @s2 = (SELECT IF(
    (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'users' AND COLUMN_NAME = 'whatsapp_marketing_opt_in') = 0,
    'ALTER TABLE ecommerce_auth_db.users ADD COLUMN whatsapp_marketing_opt_in TINYINT(1) NOT NULL DEFAULT 0',
    'SELECT 1'
));
PREPARE stmt2 FROM @s2; EXECUTE stmt2; DEALLOCATE PREPARE stmt2;

-- 2. Add cancellation timestamp and real refund tracking columns to purchase_orders
SET @s3 = (SELECT IF(
    (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'purchase_orders' AND COLUMN_NAME = 'cancelled_at') = 0,
    'ALTER TABLE ecommerce_auth_db.purchase_orders ADD COLUMN cancelled_at DATETIME(6) NULL',
    'SELECT 1'
));
PREPARE stmt3 FROM @s3; EXECUTE stmt3; DEALLOCATE PREPARE stmt3;

SET @s4 = (SELECT IF(
    (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'purchase_orders' AND COLUMN_NAME = 'refund_status') = 0,
    'ALTER TABLE ecommerce_auth_db.purchase_orders ADD COLUMN refund_status VARCHAR(40) NULL',
    'SELECT 1'
));
PREPARE stmt4 FROM @s4; EXECUTE stmt4; DEALLOCATE PREPARE stmt4;

SET @s5 = (SELECT IF(
    (SELECT COUNT(*) FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'purchase_orders' AND COLUMN_NAME = 'refund_amount') = 0,
    'ALTER TABLE ecommerce_auth_db.purchase_orders ADD COLUMN refund_amount DECIMAL(12, 2) NULL',
    'SELECT 1'
));
PREPARE stmt5 FROM @s5; EXECUTE stmt5; DEALLOCATE PREPARE stmt5;

-- 3. Create persistent transactional-outbox notifications history table with idempotency key
CREATE TABLE IF NOT EXISTS ecommerce_auth_db.notifications (
    id BIGINT NOT NULL AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    customer_id BIGINT NOT NULL,
    event_key VARCHAR(120) NOT NULL,
    notification_type VARCHAR(40) NOT NULL,
    channel VARCHAR(20) NOT NULL,
    recipient VARCHAR(160) NOT NULL,
    subject VARCHAR(255) NULL,
    message_preview TEXT NULL,
    message_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    provider_message_id VARCHAR(180) NULL,
    error_message VARCHAR(600) NULL,
    retry_count INT NOT NULL DEFAULT 0,
    max_retries INT NOT NULL DEFAULT 3,
    next_retry_at DATETIME(6) NULL,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NULL,
    sent_at DATETIME(6) NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_notifications_event_key (event_key),
    KEY idx_notifications_order (order_id),
    KEY idx_notifications_customer (customer_id),
    KEY idx_notifications_status (message_status),
    KEY idx_notifications_channel (channel),
    KEY idx_notifications_type (notification_type),
    KEY idx_notifications_created (created_at),
    CONSTRAINT fk_notifications_order FOREIGN KEY (order_id) REFERENCES ecommerce_auth_db.purchase_orders (id) ON DELETE CASCADE,
    CONSTRAINT fk_notifications_customer FOREIGN KEY (customer_id) REFERENCES ecommerce_auth_db.users (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
