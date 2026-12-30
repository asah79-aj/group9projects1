
package controller;

import dao.UserDAO;
import model.User;
import model.UserSession;
import view.UsersADMIN;

import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class UsersAdminController {

    private final UsersADMIN view;
    private final UserDAO userDAO;

    private List<User> allUsers = new ArrayList<>();
    private List<User> displayedUsers = new ArrayList<>();

    private final DefaultTableModel tableModel;

    public UsersAdminController(UsersADMIN view) {

        this.view = view;
        this.userDAO = new UserDAO();

        tableModel = new DefaultTableModel(
                new Object[]{"S.N", "Name", "Email", "Roles", "Status", "Action"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        view.getUsersTable().setModel(tableModel);

        loadUsers();

        view.getAddAdminButton().addActionListener(e -> addAdmin());

        view.getSearchField().setText("");

        view.getSearchField().getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                searchUsers();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                searchUsers();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                searchUsers();
            }
        });

        view.getUsersTable().addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int row = view.getUsersTable().rowAtPoint(e.getPoint());
                int column = view.getUsersTable().columnAtPoint(e.getPoint());

                if (row >= 0 && column == 5) {
                    deleteUser(row);
                }
            }
        });
    }

    // LOAD ALL CUSTOMERS AND ADMINS
    private void loadUsers() {

        try {

            allUsers = userDAO.getAllUsers();

            searchUsers();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to load users: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // DISPLAY USERS IN TABLE
    private void displayUsers(List<User> users) {

        tableModel.setRowCount(0);

        displayedUsers = new ArrayList<>(users);

        int serialNumber = 1;

        for (User user : displayedUsers) {

            tableModel.addRow(new Object[]{
                serialNumber++,
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.getStatus(),
                "Delete"
            });
        }
    }

    // SEARCH BY NAME OR EMAIL
    private void searchUsers() {

        String keyword = view.getSearchField()
                .getText()
                .trim()
                .toLowerCase();

        List<User> filteredUsers = new ArrayList<>();

        for (User user : allUsers) {

            String name = user.getFullName() == null
                    ? "" : user.getFullName().toLowerCase();

            String email = user.getEmail() == null
                    ? "" : user.getEmail().toLowerCase();

            if (name.contains(keyword) || email.contains(keyword)) {
                filteredUsers.add(user);
            }
        }

        displayUsers(filteredUsers);
    }

    // ADD NEW ADMIN
    private void addAdmin() {

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        panel.add(new JLabel("Admin Full Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Admin Gmail:"));
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(
                view,
                panel,
                "Add New Admin",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String fullName = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please fill in all fields!"
            );

            return;
        }

        if (!email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!"
            );

            return;
        }

        if (password.length() < 8
                || !password.matches(".*[A-Z].*")
                || !password.matches(".*[a-z].*")
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[^A-Za-z0-9].*")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Password must contain at least 8 characters, "
                    + "uppercase, lowercase, number and special character!"
            );

            return;
        }

        try {

            if (userDAO.emailExists(email)) {

                JOptionPane.showMessageDialog(
                        view,
                        "This email is already registered!"
                );

                return;
            }

            boolean success = userDAO.addAdmin(
                    fullName,
                    email,
                    password
            );

            if (success) {

                JOptionPane.showMessageDialog(
                        view,
                        "New admin added successfully!"
                );

                loadUsers();

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to add admin!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Error adding admin: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // PERMANENTLY DELETE USER
    private void deleteUser(int row) {

        if (row < 0 || row >= displayedUsers.size()) {
            return;
        }

        User selectedUser = displayedUsers.get(row);

        User currentAdmin = UserSession.getCurrentUser();

        int currentAdminId = currentAdmin == null
                ? -1 : currentAdmin.getId();

        if (selectedUser.getId() == currentAdminId) {

            JOptionPane.showMessageDialog(
                    view,
                    "You cannot delete your own account!"
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to permanently delete "
                + selectedUser.getFullName() + "?\n\n"
                + "This action cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            boolean deleted = userDAO.deleteUser(
                    selectedUser.getId(),
                    currentAdminId
            );

            if (deleted) {

                JOptionPane.showMessageDialog(
                        view,
                        "User deleted successfully!"
                );

                loadUsers();

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "User could not be deleted."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to delete this user.\n"
                    + "The account may be linked to existing orders or payments.\n\n"
                    + e.getMessage(),
                    "Delete Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
