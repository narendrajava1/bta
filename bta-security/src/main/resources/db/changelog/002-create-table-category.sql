CREATE TABLE categories (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                category_id VARCHAR(255) UNIQUE,
                                name VARCHAR(255) UNIQUE,
                                description TEXT,
                                category_icon VARCHAR(255),
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                user_id BIGINT NOT NULL,

                                CONSTRAINT fk_category_user
                                    FOREIGN KEY (user_id)
                                        REFERENCES users (id)
                                        ON DELETE CASCADE
);


CREATE INDEX idx_category_user ON categories(user_id);
CREATE INDEX idx_category_name ON categories(name);
