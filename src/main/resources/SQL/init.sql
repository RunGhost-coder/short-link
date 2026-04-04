CREATE DATABASE IF NOT EXISTS shortlink;
USE shortlink;

CREATE TABLE link (
                      id BIGINT PRIMARY KEY AUTO_INCREMENT,
                      short_code VARCHAR(32) NOT NULL UNIQUE COMMENT '短链码',
                      long_url VARCHAR(512) NOT NULL COMMENT '原始长链接',
                      click_count INT DEFAULT 0 COMMENT '点击次数',
                      create_time DATETIME DEFAULT NOW()
);