package database;

import models.User;
import models.Contact;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class ManageDatabase {

    public static User getUser(String username) {
        String query = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
       } catch (SQLException e) {
           System.err.println("Error getting user: " + e.getMessage());
       }    
       return null;
    }

    public static List<User> getUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT * FROM users ORDER BY name";
        try (Connection conn = ConnectDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
       } catch (SQLException e) {
           System.err.println("Error getting all users: " + e.getMessage());
       }    
       return users;
    }

    public static boolean userUpdate(User user) {
        String query = "UPDATE users SET username = ?, password_hash = ?, name = ?, surname = ?, role = ?, updated_at = NOW() WHERE user_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPasswordHash());
            pstmt.setString(3, user.getName());
            pstmt.setString(4, user.getSurname());
            pstmt.setString(5, user.getRole());
            pstmt.setInt(6, user.getUserId());
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error updating user: " + e.getMessage());
           return false;
       }        
    }

    public static boolean userAdd(User user) {
        String query = "INSERT INTO users (username, password_hash, name, surname, role, created_at, updated_at) VALUES (?, ?, ?, ?, ?, NOW(), NOW())";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPasswordHash());
            pstmt.setString(3, user.getName());
            pstmt.setString(4, user.getSurname());
            pstmt.setString(5, user.getRole());
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error adding user: " + e.getMessage());
           return false;
       }        
    }

    public static boolean userDelete(int userId) {
        String query = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, userId);
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error deleting user: " + e.getMessage());
           return false;
       }        
    }

    public static boolean passwordChange(int userId, String newPassword) {
        String query = "UPDATE users SET password_hash = ?, updated_at = NOW() WHERE user_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newPassword);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error changing password: " + e.getMessage());
           return false;
       }        
    }

    // --- SENİN İÇİN EKLENEN YENİ METOD (LİSTELEME İÇİN) ---
    public static ArrayList<Contact> getAllContacts() {
        ArrayList<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts";
        try (Connection conn = ConnectDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
                while (rs.next()) {
                    contacts.add(extractContactFromResultSet(rs));
                }
        } catch (SQLException e) {
           System.err.println("Error getting all contacts: " + e.getMessage());
       }    
       return contacts;
    }
    // -----------------------------------------------------

    public static List<Contact> getContacts(int userId) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts ORDER BY first_name, last_name";
        try (Connection conn = ConnectDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
                while (rs.next()) {
                    contacts.add(extractContactFromResultSet(rs));
                }
        } catch (SQLException e) {
           System.err.println("Error getting contacts: " + e.getMessage());
       }    
       return contacts;
    }

    public static Contact getContactById(int contactId) {
        String query = "SELECT * FROM contacts WHERE contact_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, contactId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractContactFromResultSet(rs);
                } 
            }
       } catch (SQLException e) {
           System.err.println("Error getting contact by ID: " + e.getMessage());
       }
       return null;
    }

    public static boolean contactAdd(Contact contact) {
        String query = "INSERT INTO contacts (first_name, middle_name, last_name, nickname, phone_primary, phone_secondary, email, linkedin_url, birth_date, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), NOW())";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getMiddleName());
            pstmt.setString(3, contact.getLastName());
            pstmt.setString(4, contact.getNickname());
            pstmt.setString(5, contact.getPhonePrimary());
            pstmt.setString(6, contact.getPhoneSecondary());
            pstmt.setString(7, contact.getEmail());
            pstmt.setString(8, contact.getLinkedinUrl());
            if (contact.getBirthDate() != null) {
                pstmt.setDate(9, java.sql.Date.valueOf(contact.getBirthDate()));
            } else {
                pstmt.setNull(9, java.sql.Types.DATE);
            }
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error adding contact: " + e.getMessage());
           return false;
       }        
    }

    public static boolean contactDelete(int contactId) {
        String query = "DELETE FROM contacts WHERE contact_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, contactId);
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error deleting contact: " + e.getMessage());
           return false;
       }
    }

    public static boolean contactUpdate(Contact contact) {
        String query = "UPDATE contacts SET first_name = ?, middle_name = ?, last_name = ?, nickname = ?, phone_primary = ?, phone_secondary = ?, email = ?, linkedin_url = ?, birth_date = ?, updated_at = NOW() WHERE contact_id = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getMiddleName());
            pstmt.setString(3, contact.getLastName());
            pstmt.setString(4, contact.getNickname());
            pstmt.setString(5, contact.getPhonePrimary());
            pstmt.setString(6, contact.getPhoneSecondary());
            pstmt.setString(7, contact.getEmail());
            pstmt.setString(8, contact.getLinkedinUrl());
            if (contact.getBirthDate() != null) {
                pstmt.setDate(9, java.sql.Date.valueOf(contact.getBirthDate()));
            } else {
                pstmt.setNull(9, java.sql.Types.DATE);
            }
            pstmt.setInt(10, contact.getContactId());
            return pstmt.executeUpdate() > 0;
       } catch (SQLException e) {
           System.err.println("Error updating contact: " + e.getMessage());
           return false;
       }        
    }

    public static List<Contact> searchContacts(String field, String value) {
        List<Contact> contacts = new ArrayList<>();
        // DİKKAT: Burada "WHERE" kelimesinden sonra boşluk bırakmayı unutmuşuz, düzelttim.
        String query = "SELECT * FROM contacts WHERE " + field + " LIKE ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, "%" + value + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    contacts.add(extractContactFromResultSet(rs));
                }
            }
       } catch (SQLException e) {
           System.err.println("Error searching contacts: " + e.getMessage());
       }    
       return contacts;
    }

    public static List<Contact> searchContactsMultiField(String query) {
        List<Contact> contacts = new ArrayList<>();
        // ESKİSİ: CONCAT(...) -> NULL veri varsa patlıyordu.
        // YENİSİ: CONCAT_WS(' ', ...) -> NULL verileri atlar, sadece dolu olanları birleştirir.
        String sql = "SELECT * FROM contacts WHERE CONCAT_WS(' ', first_name, middle_name, last_name, nickname, phone_primary, phone_secondary, email, linkedin_url) LIKE ?";
        
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
               pstmt.setString(1, "%" + query + "%");
               try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    contacts.add(extractContactFromResultSet(rs));
                }
             }
       } catch (SQLException e) {
           System.err.println("Error searching contacts multi-field: " + e.getMessage());
       }    
       return contacts;
    }

    private static User extractUserFromResultSet(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("password_hash"),
                rs.getString("name"),
                rs.getString("surname"),
                rs.getString("role"),
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null,
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null
        );
    }
    private static Contact extractContactFromResultSet(ResultSet rs) throws SQLException {
        java.sql.Date birthDateSql = rs.getDate("birth_date");
        LocalDate birthDate = birthDateSql != null ? birthDateSql.toLocalDate() : null;

        return new Contact(
                rs.getInt("contact_id"),
                rs.getString("first_name"),
                rs.getString("middle_name"),
                rs.getString("last_name"),
                rs.getString("nickname"),
                rs.getString("phone_primary"),
                rs.getString("phone_secondary"),
                rs.getString("email"),
                rs.getString("linkedin_url"),
                birthDate,
                rs.getTimestamp("created_at") != null ? rs.getTimestamp("created_at").toLocalDateTime() : null,
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null
        );
    }

    public static List<Contact> searchByLastName(String value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByLastName'");
    }

    public static List<Contact> searchByNickname(String value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByNickname'");
    }

    public static List<Contact> searchByEmail(String value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByEmail'");
    }

    public static List<Contact> searchByFirstName(String value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByFirstName'");
    }

    public static List<Contact> searchByPhone(String value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByPhone'");
    }

    public static List<Contact> searchByFirstNameAndBirthMonth(String name, int month) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByFirstNameAndBirthMonth'");
    }

    public static List<Contact> searchByPhoneAndEmail(String phoneSub, String emailSub) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByPhoneAndEmail'");
    }

    public static List<Contact> searchByLastNameWithLinkedIn(String lastName) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByLastNameWithLinkedIn'");
    }

    public static List<Contact> searchByFirstAndLastName(String first, String last) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByFirstAndLastName'");
    }

    public static List<Contact> searchByBirthYearAndEmailDomain(int year, String domain) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchByBirthYearAndEmailDomain'");
    }

    public static List<Contact> sortContacts(String field, boolean ascending) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sortContacts'");
    }

    public static boolean updateContactBasicInfo(int contactId, String firstName, String middleName, String lastName,
            String nickname, String phonePrimary, String phoneSecondary, String email, String linkedin,
            LocalDate birthDate) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateContactBasicInfo'");
    }
}