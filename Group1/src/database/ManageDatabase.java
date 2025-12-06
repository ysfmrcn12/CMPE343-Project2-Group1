package database;

import models.User;
import models.Contact;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class ManageDatabase {
    /**
     * 
     * @param username username
     * @return return
     */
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

    /**
     * 
     * @param user user
     * @return return
     */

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

    /**
     * 
     * @param user user
     * @return return
     */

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
    /**
     * 
     * @param userId userId
     * @return return
     */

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

    /**
     * 
     * @param userId ıd
     * @param newPassword password
     * @return return
     */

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

    /**
     * 
     * @param field field
     * @param isAsc asc
     * @return return
     */
    public static ArrayList<Contact> getContactsSorted(String field, boolean isAsc) {
        ArrayList<Contact> contacts = new ArrayList<>();

        String dbField = "first_name";
        switch (field) {
            case "first_name": dbField = "first_name"; break;
            case "last_name": dbField = "last_name"; break;
            case "phone_primary": dbField = "phone_primary"; break;
            default: dbField = "first_name";
        }

        String order = isAsc ? "ASC" : "DESC";
        String query = "SELECT * FROM contacts ORDER BY " + dbField + " " + order;

        try (Connection conn = ConnectDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error sorting contacts: " + e.getMessage());
        }
        return contacts;
    }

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

    /**
     * 
     * @param contactId id
     * @return id
     */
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

    /**
     * 
     * @param contact contact
     * @return contact
     */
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

    /**
     * 
     * @param contactId id
     * @return delete
     */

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

    /**
     * 
     * @param contact contact
     * @return update
     */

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



    public static List<Contact> searchByFirstName(String value) {
        return searchContacts("first_name", value);
    }

    public static List<Contact> searchByLastName(String value) {
        return searchContacts("last_name", value);
    }

    public static List<Contact> searchByNickname(String value) {
        return searchContacts("nickname", value);
    }

    public static List<Contact> searchByEmail(String value) {
        return searchContacts("email", value);
    }

    public static List<Contact> searchByPhone(String value) {
        return searchContacts("phone_primary", value);
    }

    /**
     * 
     * @param name name
     * @param month month
     * @return search
     */
    public static List<Contact> searchByFirstNameAndBirthMonth(String name, int month) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts WHERE first_name LIKE ? AND MONTH(birth_date) = ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + name + "%");
            pstmt.setInt(2, month);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searchByFirstNameAndBirthMonth: " + e.getMessage());
        }
        return contacts;
    }

    /**
     * 
     * @param phoneSub phone
     * @param emailSub email
     * @return search
     */
    public static List<Contact> searchByPhoneAndEmail(String phoneSub, String emailSub) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts WHERE phone_primary LIKE ? AND email LIKE ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + phoneSub + "%");
            pstmt.setString(2, "%" + emailSub + "%");

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searchByPhoneAndEmail: " + e.getMessage());
        }
        return contacts;
    }

    public static List<Contact> searchByLastNameWithLinkedIn(String lastName) {
        List<Contact> contacts = new ArrayList<>();

        String query = "SELECT * FROM contacts WHERE last_name LIKE ? AND linkedin_url IS NOT NULL AND linkedin_url <> ''";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + lastName + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searchByLastNameWithLinkedIn: " + e.getMessage());
        }
        return contacts;
    }

    /**
     * 
     * @param first first
     * @param last last
     * @return search
     */

    public static List<Contact> searchByFirstAndLastName(String first, String last) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts WHERE first_name LIKE ? AND last_name LIKE ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + first + "%");
            pstmt.setString(2, "%" + last + "%");

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searchByFirstAndLastName: " + e.getMessage());
        }
        return contacts;
    }

    /**
     * 
     * @param year year
     * @param domain domain
     * @return search
     */

    public static List<Contact> searchByBirthYearAndEmailDomain(int year, String domain) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts WHERE YEAR(birth_date) = ? AND email LIKE ?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, year);
            pstmt.setString(2, "%" + domain + "%");

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                contacts.add(extractContactFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searchByBirthYearAndEmailDomain: " + e.getMessage());
        }
        return contacts;
    }


    public static List<Contact> sortContacts(String field, boolean ascending) {
        return getContactsSorted(field, ascending);
    }


    public static boolean updateContactBasicInfo(int contactId, String firstName, String middleName, String lastName, String nickname,
                                                 String phonePrimary, String phoneSecondary, String email, String linkedin, LocalDate birthDate) {
        String query = "UPDATE contacts SET first_name=?, middle_name=?, last_name=?, nickname=?, phone_primary=?, " +
                "phone_secondary=?, email=?, linkedin_url=?, birth_date=?, updated_at=NOW() WHERE contact_id=?";
        try (Connection conn = ConnectDatabase.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, firstName);
            pstmt.setString(2, middleName);
            pstmt.setString(3, lastName);
            pstmt.setString(4, nickname);
            pstmt.setString(5, phonePrimary);
            pstmt.setString(6, phoneSecondary);
            pstmt.setString(7, email);
            pstmt.setString(8, linkedin);
            if (birthDate != null) {
                pstmt.setDate(9, java.sql.Date.valueOf(birthDate));
            } else {
                pstmt.setNull(9, java.sql.Types.DATE);
            }
            pstmt.setInt(10, contactId);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updateContactBasicInfo: " + e.getMessage());
            return false;
        }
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
}