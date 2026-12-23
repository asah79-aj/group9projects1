
package model;

import dao.UserDAO;

public class SignUpModel {

    private final UserDAO userDAO;

    public SignUpModel() {
        userDAO = new UserDAO();
    }

    public String register(
            String name,
            String email,
            String phone,
            String password,
            String confirmPassword,
            boolean accepted) {

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || password == null || password.isEmpty()
                || confirmPassword == null || confirmPassword.isEmpty()) {

            return "Please fill in all fields!";
        }

        name = name.trim();
        email = email.trim();
        phone = phone.trim();

        if (!name.matches("^[A-Za-z]+(?: [A-Za-z]+)*$")) {
            return "Please enter a valid name using letters only!";
        }

        if (!email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$")) {
            return "Please enter a valid Gmail address!";
        }

        if (!phone.matches("[0-9]{10}")) {
            return "Enter a valid 10-digit phone number!";
        }

        if (password.length() < 8
                || !password.matches(".*[A-Z].*")
                || !password.matches(".*[a-z].*")
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[@#$%!&*].*")) {

            return "Password must contain at least 8 characters, "
                    + "uppercase, lowercase, number and special character!";
        }

        if (!password.equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        if (!accepted) {
            return "Please accept Terms and Conditions!";
        }

        if (userDAO.emailExists(email)) {
            return "This email is already registered!";
        }

        if (userDAO.phoneExists(phone)) {
            return "This phone number is already registered!";
        }

        User user = new User(name, email, phone, password);

        if (userDAO.registerUser(user)) {
            return "SUCCESS";
        }

        return "Registration failed! Check your database connection.";
    }
}
