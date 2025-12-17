package com.SP25bcs136.project;
    public abstract class User {
        private String email;
        private String password;

        protected User(String email, String password) {
            this.email = email;
            this.password = password;
        }

        public String getEmail() { return email; }
        public boolean checkPassword(String candidate) {
            return password != null && password.equals(candidate);
        }

        public void setPassword(String newPassword) { this.password = newPassword; }
    }


