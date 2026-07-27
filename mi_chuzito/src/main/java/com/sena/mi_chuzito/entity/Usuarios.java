package entity;

public class Usuarios {
    long id;
    String name;
    String email;
    String password;

    void setId(long id1) {
        id = id1;
    }

    long getId() {
        return id;
    }

    void setName(String name1) {
        name = name1;
    }
    String getName() {
        return name;
    }
    void setEmail(String email1) {
        email = email1;
    }
    String getEmail() {
        return email;
    }

    void setPassword(String password1) {
        password = password1;
    }

    String getPassword() {
        return password;
    }
}