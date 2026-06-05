package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.io.Serializable;

public class Admin implements Serializable {
    private final String username;
    private final String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean authenticate(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    @Override
    public String toString() {
        return "Admin: " + username;
    }
}