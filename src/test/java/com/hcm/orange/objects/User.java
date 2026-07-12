package com.hcm.orange.objects;

public class User {

        private String role;
        private String employeeName;
        private String status;
        private String username;
        private String password;

        public User(String role,
                    String employeeName,
                    String status,
                    String username,
                    String password) {

            this.role = role;
            this.employeeName = employeeName;
            this.status = status;
            this.username = username;
            this.password = password;
        }

        public String getRole() {
            return role;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public String getStatus() {
            return status;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

//    private String email;
//    private String password;
//    private String firstName;
//    private String lastName;
//
//    public User(String firstName, String lastName, String email, String password){
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.email = email;
//        this.password = password;
//
//
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//    public void setFirstName(String firstName) {
//        this.firstName = firstName;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }

}
