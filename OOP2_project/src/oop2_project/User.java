package oop2_project;

public abstract class User {
    protected int userId;
    protected String name;
    protected String email;
    protected String password;
    protected String role;

    public User(int userId, String name, String email, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public abstract void showDashboard();
}

class Student extends User {
    public Student(int userId, String name, String email, String password) {
        super(userId, name, email, password, "student");
    }

    @Override
    public void showDashboard() {
        new StudentDashboard(userId).setVisible(true);
    }
}

class Admin extends User {
    public Admin(int userId, String name, String email, String password) {
        super(userId, name, email, password, "admin");
    }

    @Override
    public void showDashboard() {
        new AdminDashboard().setVisible(true);
    }
}

class Instructor extends User {
    public Instructor(int userId, String name, String email, String password) {
        super(userId, name, email, password, "instructor");
    }

    @Override
    public void showDashboard() {
        new InstructorDashboard(userId).setVisible(true);
    }
}
