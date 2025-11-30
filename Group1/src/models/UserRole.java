package models;

public enum UserRole {
    TESTER("Tester"),
    JUNIOR_DEVELOPER("Junior Developer"),
    SENIOR_DEVELOPER("Senior Developer"),
    MANAGER("Manager");

    private final String roleName;

    UserRole(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }

    public static UserRole fromString(String role) {
        for (UserRole ur : UserRole.values()) {
            if (ur.roleName.equalsIgnoreCase(role) || ur.name().equalsIgnoreCase(role)) {
                return ur;
            }
        }
        return null;
    }
}

