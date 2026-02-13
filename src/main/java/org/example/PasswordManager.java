package org.example;

import java.util.Objects;

public class PasswordManager {
    private String password;

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean checkPassword(String input) {
        return Objects.equals(password, input);
    }
}
