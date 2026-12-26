-- Add salt column to users table
ALTER TABLE users ADD COLUMN salt VARCHAR(255) NOT NULL AFTER password;

-- Update existing users with random salts (this is a one-time operation)
UPDATE users SET salt = (
    SELECT TO_BASE64(RANDOM_BYTES(16))
) WHERE salt IS NULL;

-- Add is_admin column to users table
ALTER TABLE users ADD COLUMN is_admin BOOLEAN DEFAULT FALSE;

-- Create scores table
CREATE TABLE IF NOT EXISTS scores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    score INT NOT NULL,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE
); 