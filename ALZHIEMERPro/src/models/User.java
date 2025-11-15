package models;

public class User {
    private String username;
    private String password;
    private String fullName;
    private int age;

    public User(String username, String password, String fullName, int age) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.age = age;
    }
    public User() {
        
    }
    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public int getAge() { return age; }
  
    // Setters
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setAge(int age) { this.age = age; }

    // For displaying info
    public void displayUser() {
        System.out.println("Name: " + fullName + " | Age: " + age);
    }
}

