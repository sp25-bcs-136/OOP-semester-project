package com.SP25bcs136.project;

    public class LoginService {
        private final UserService<Student> userService;

        public LoginService(UserService<Student> userService) {
            this.userService = userService;
        }

        public Result<Student> login(String email, String password) {
            if (userService.authenticate(email, password)) {
                return new Result<>(userService.findByEmail(email).get(), true, "Login successful.");
            }
            return new Result<>(null, false, "Invalid credentials.");
        }
    }


