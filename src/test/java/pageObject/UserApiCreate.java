package pageObject;

import java.util.concurrent.ThreadLocalRandom;

public class UserApiCreate {
    private final String email;
    private final String password;
    private final String name;

    public UserApiCreate(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public static UserApiCreate random() {
        var random = ThreadLocalRandom.current();
        String randomEmail = random.nextInt() + "@yandex.ru";
        return new UserApiCreate(randomEmail, "qwerty09876", "Sergey");
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }
}