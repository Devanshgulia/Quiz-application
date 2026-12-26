package db;

import constants.CommonConstants;

import java.sql.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Base64;

// JDBC - Java Database Connectivity
// this class will be our gateway in accessing our MySQL database
public class MYJDBC {
    private static final String HASH_ALGORITHM = "SHA-256";
    
    private static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(CommonConstants.DB_URL,
                CommonConstants.DB_USERNAME, CommonConstants.DB_PASSWORD);
        createScoresTable(connection);
        return connection;
    }

    private static void createScoresTable(Connection connection) {
        try {
            // Create users table with proper case and engine
            String createUsersTable = "CREATE TABLE " + CommonConstants.DB_USERS_TABLE_NAME + " (" +
                                    "username VARCHAR(255) NOT NULL PRIMARY KEY, " +
                                    "password VARCHAR(255) NOT NULL, " +
                                    "salt VARCHAR(255) NOT NULL, " +
                                    "is_admin BOOLEAN DEFAULT FALSE" +
                                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";
            try (Statement stmt = connection.createStatement()) {
                stmt.execute(createUsersTable);
                System.out.println("Users table created successfully");
            }

            // Create scores table with foreign key
            String createScoresTable = "CREATE TABLE scores (" +
                                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                     "username VARCHAR(255) NOT NULL, " +
                                     "score INT NOT NULL, " +
                                     "date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                                     "FOREIGN KEY (username) REFERENCES " + CommonConstants.DB_USERS_TABLE_NAME + "(username) ON DELETE CASCADE" +
                                     ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";
            try (Statement stmt = connection.createStatement()) {
                stmt.execute(createScoresTable);
                System.out.println("Scores table created successfully");
            }
        } catch (SQLException e) {
            System.err.println("Error creating/checking tables: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Generate a random salt
    private static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    // Hash password with salt
    private static String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance(HASH_ALGORITHM);
            md.update(salt.getBytes());
            byte[] hashedPassword = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hashedPassword);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    // register new user to the database
    // true - register success
    // false - register failure
    public static boolean register(String username, String password) {
        Connection connection = null;
        try {
            connection = getConnection();
            
            // first check if the username already exists in the database
            if (!checkUser(username)) {
                System.out.println("\nRegistering new user: " + username);
                
                // Generate salt and hash password
                String salt = generateSalt();
                String hashedPassword = hashPassword(password, salt);
                System.out.println("Generated salt and hashed password for registration");
                System.out.println("Salt: " + salt);
                System.out.println("Hashed password: " + hashedPassword);
                
                // create insert query
                String sql = "INSERT INTO " + CommonConstants.DB_USERS_TABLE_NAME + "(username, password, salt)" +
                            "VALUES(?, ?, ?)";
                
                try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    pstmt.setString(2, hashedPassword);
                    pstmt.setString(3, salt);
                    
                    // update db with new user
                    int rowsAffected = pstmt.executeUpdate();
                    System.out.println("Registration complete. Rows affected: " + rowsAffected);
                    
                    return rowsAffected > 0;
                }
            } else {
                System.out.println("Username " + username + " already exists");
            }
        } catch (SQLException e) {
            System.err.println("Registration error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        return false;
    }

    // check if username already exists in the database
    // false - user doesn't exists
    // true - user exists in the database
    public static boolean checkUser(String username){
        Connection connection = null;
        try {
            connection = getConnection();

            String sql = "SELECT username FROM " + CommonConstants.DB_USERS_TABLE_NAME +
                        " WHERE username = ?";
            
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, username);
                try (ResultSet rs = pstmt.executeQuery()) {
                    // check to see if the result set is empty
                    // if it is empty it means that there was no data row that contains the username
                    // (i.e user does not exist)
                    if(!rs.isBeforeFirst()){
                        System.out.println("No user found with username: " + username);
                        return false;
                    } else {
                        System.out.println("User found with username: " + username);
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Check user error: " + e.getMessage());
            return false; // Return false on error to allow registration
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        //return true;
    }

    // validate login credentials by checking to see if username/password pair exists in the database
    public static boolean validateLogin(String username, String password) {
        Connection connection = null;
        try {
            connection = getConnection();
            System.out.println("\nAttempting to validate login for user: " + username);

            // create select query to get user's salt and hashed password
            String sql = "SELECT password, salt FROM " + CommonConstants.DB_USERS_TABLE_NAME +
                        " WHERE username = ?";
            
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, username);
                System.out.println("Executing query: " + sql + " with username: " + username);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (!rs.isBeforeFirst()) {
                        System.out.println("No user found with username: " + username);
                        return false;
                    }

                    // Get the stored salt and hashed password
                    rs.next();
                    String storedHashedPassword = rs.getString("password");
                    String salt = rs.getString("salt");
                    System.out.println("Retrieved stored password hash and salt for user: " + username);

                    // Hash the provided password with the stored salt
                    String hashedInputPassword = hashPassword(password, salt);
                    System.out.println("Comparing password hashes:");
                    System.out.println("Stored hash : " + storedHashedPassword);
                    System.out.println("Input hash  : " + hashedInputPassword);

                    // Compare the hashed passwords
                    boolean matches = storedHashedPassword.equals(hashedInputPassword);
                    System.out.println("Password validation " + (matches ? "successful" : "failed") + " for user: " + username);
                    return matches;
                }
            }
        } catch (SQLException e) {
            System.err.println("Login validation error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        return false;
    }

    // Add a new score for a user
    public static boolean addScore(String username, int score) {
        Connection connection = null;
        try {
            connection = getConnection();
            System.out.println("Attempting to add score for user: " + username + ", score: " + score);

            String sql = "INSERT INTO scores (username, score) VALUES (?, ?)";
            
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, username);
                pstmt.setInt(2, score);
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Score added successfully. Rows affected: " + rowsAffected);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error adding score: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        return false;
    }

    // Get top scores for the leaderboard
    public static List<String[]> getLeaderboard(int limit) {
        List<String[]> leaderboard = new ArrayList<>();
        Connection connection = null;
        try {
            connection = getConnection();
            System.out.println("Attempting to fetch leaderboard with limit: " + limit);

            String sql = "SELECT username, score, date FROM scores ORDER BY score DESC LIMIT ?";
            
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, limit);
                try (ResultSet rs = pstmt.executeQuery()) {
                    int count = 0;
                    while (rs.next()) {
                        String[] row = new String[3];
                        row[0] = rs.getString("username");
                        row[1] = String.valueOf(rs.getInt("score"));
                        row[2] = rs.getTimestamp("date").toString();
                        leaderboard.add(row);
                        count++;
                        System.out.println("Found score entry: " + row[0] + " - " + row[1] + " - " + row[2]);
                    }
                    System.out.println("Total scores found: " + count);
                }
            }
        } catch (SQLException e) {
            System.err.println("Leaderboard error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        return leaderboard;
    }

    // Check if user is admin
    public static boolean isAdmin(String username) {
        Connection connection = null;
        try {
            connection = getConnection();

            String sql = "SELECT is_admin FROM users WHERE username = ?";
            
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, username);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return rs.getBoolean("is_admin");
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Admin check error: " + e.getMessage());
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        return false;
    }

    public static void checkDatabase() {
        Connection connection = null;
        try {
            connection = getConnection();
            System.out.println("Database connection successful");
            
            // Check users table
            DatabaseMetaData dbm = connection.getMetaData();
            ResultSet usersTable = dbm.getTables(null, null, CommonConstants.DB_USERS_TABLE_NAME.toLowerCase(), null);
            if (usersTable.next()) {
                System.out.println("Users table exists");
            } else {
                System.out.println("Users table does not exist!");
            }
            
            // Check scores table
            ResultSet scoresTable = dbm.getTables(null, null, "scores", null);
            if (scoresTable.next()) {
                System.out.println("Scores table exists");
            } else {
                System.out.println("Scores table does not exist!");
            }
            
        } catch (SQLException e) {
            System.err.println("Database check error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
}