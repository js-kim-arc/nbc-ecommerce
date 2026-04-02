
package src.Admin.domain;

public class Admin {

    private static final int MAX_FAIL = 3;

    private final String password;
    private int failCount;

    public Admin(String password) {
        this.password = password;
        this.failCount = 0;
    }

    public boolean authenticate(String input) {
        if (input == null || input.isBlank()) {
            failCount++;
            return false;
        }
        if (password.equals(input)) {
            failCount = 0;
            return true;
        }
        failCount++;
        return false;
    }

    public int getFailCount() { return failCount; }

    public boolean isLocked() { return failCount >= MAX_FAIL; }

    public void resetFailCount() { this.failCount = 0; }
}