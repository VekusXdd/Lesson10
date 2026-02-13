package org.example;

public class Main {
    static void main() {
        User user = new User();
        user.setName("Данил");
        user.setAge(23);

        System.out.printf("Имя: %s, возраст: %d\n", user.getName(), user.getAge());

        PasswordManager manager = new PasswordManager();
        manager.setPassword("123");

        System.out.printf("Пароли совпадают? %b\n", manager.checkPassword("345"));
        System.out.printf("Пароли совпадают? %b\n", manager.checkPassword("123"));
    }
}
