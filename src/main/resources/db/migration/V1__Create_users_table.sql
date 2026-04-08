-- TABLE: users — Stores user account information

CREATE TABLE users
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'User ID',
    email      VARCHAR(255) NOT NULL UNIQUE COMMENT 'Login email',
    password   VARCHAR(255) NOT NULL COMMENT 'Hashed password',
    full_name  VARCHAR(255) COMMENT 'User full name',
    phone      VARCHAR(20) COMMENT 'Phone number',
    role       VARCHAR(20)  NOT NULL DEFAULT 'USER' COMMENT 'USER | ADMIN | SUPER_ADMIN',
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by BIGINT NULL COMMENT 'Creator user ID (nullable, self-reference after user exists)',
    updated_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by BIGINT NULL COMMENT 'Last updated by user ID',
    is_deleted TINYINT(1) NOT NULL DEFAULT 0 COMMENT '0: active, 1: soft deleted',

    CONSTRAINT fk_users_created_by FOREIGN KEY (created_by) REFERENCES users (id) ON DELETE SET NULL,
    CONSTRAINT fk_users_updated_by FOREIGN KEY (updated_by) REFERENCES users (id) ON DELETE SET NULL
) COMMENT 'Stores user account information';

-- Default SUPER_ADMIN account (change password immediately after deployment).
-- Email: super.admin@photobook.com | Initial password: SuperAdmin#ChangeMe1 (BCrypt strength 10)

INSERT INTO users (email, password, full_name, phone, role, created_by, updated_by, is_deleted)
VALUES ('super.admin@photobook.com',
        '$2b$10$ulQszBnInN/eQxsAaSHtBut7ESyGTjIyMb1dc4EgE1Fa9iOuWU9Ye',
        'System Super Administrator',
        NULL,
        'SUPER_ADMIN',
        NULL,
        NULL,
        0);
