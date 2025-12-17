package com.SP25bcs136.project;

public class RegisterService {

    private final UserService<Student> userService;

    public RegisterService(UserService<Student> userService) {
        this.userService = userService;
    }

    public Result<Student> registerStudent(String email, String password) {

        if (email == null || !email.contains("@") || !email.contains(".")) {
            return new Result<>(null, false, "Invalid email format.");
        }

        email = email.trim().toLowerCase();

        if (password == null || password.trim().length() < 5) {
            return new Result<>(null, false, "Password must be at least 5 characters.");
        }

        Student student = new Student(email, password);

        if (!userService.register(student)) {
            return new Result<>(null, false, "Email already registered.");
        }
       else
        return new Result<>(student, true, "Registered successfully.");

    }}





