package authentication;

import models.User;
import database.ManageDatabase;

public class ManagerLogin {
    private User currentUser;

    public ManagerLogin() {
        this.currentUser = null;
    }

    public boolean login(String username, String password) {
        User user = ManageDatabase.getUser(username);
        if (user != null && PasswordHasher.verifyPassword(password, user.getPasswordHash())) {
            this.currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if(currentUser == null) {
            return false;
        }

        if(!PasswordHasher.verifyPassword(oldPassword, currentUser.getPasswordHash())) {
            return false;
        }

        String newHashedPassword = PasswordHasher.hashPassword(newPassword);
        boolean success = ManageDatabase.passwordChange(currentUser.getUserId(), newHashedPassword);
        
        if(success) {
            currentUser.setPasswordHash(newHashedPassword);
        }
        return success;
    }         
}