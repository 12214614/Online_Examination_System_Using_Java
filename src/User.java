public class User {
    private String name;
    private String password;
    private String registrationNumber;

    public User(String name, String password, String registrationNumber) {
        this.name = name;
        this.password = password;
        this.registrationNumber = registrationNumber;
    }

    public String getName() {
        return name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }
}