
package controller;

import model.SignUpModel;

import view.SingnUpFram;
import view.LoginFram;
import view.ContinuewithGooglefram;

import javax.swing.JOptionPane;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class SignUpController {

    private final SingnUpFram view;
    private final SignUpModel signUpModel;

    private boolean termsAccepted = false;

    public SignUpController(SingnUpFram view) {

        this.view = view;
        this.signUpModel = new SignUpModel();

        // PHONE NUMBER PREFIX
        view.getPhoneNumberField().setText("+977 ");
        setPhoneNumberValidation();

        // FULL NAME VALIDATION
        setFullNameValidation();

        // TERMS AND CONDITIONS
        view.getTermsButton().addActionListener(e -> {

            termsAccepted = !termsAccepted;

            view.getTermsButton().setText(
                    termsAccepted ? "✓" : ""
            );
        });
    }

    // =====================================
    // REGISTER USER
    // =====================================

    public void registerUser() {

        String name = view.getFullNameField()
                .getText().trim();

        String email = view.getEmailField()
                .getText().trim();

        String phone = view.getPhoneNumberField()
                .getText()
                .replace("+977", "")
                .replaceAll("[^0-9]", "")
                .trim();

        String password = new String(
                view.getPasswordField().getPassword()
        );

        String confirmPassword = new String(
                view.getConfirmPasswordField().getPassword()
        );

        // CALL SIGNUP MODEL
        String result = signUpModel.register(
                name,
                email,
                phone,
                password,
                confirmPassword,
                termsAccepted
        );

        // REGISTRATION SUCCESS
        if ("SUCCESS".equals(result)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Account Created Successfully!\n"
                    + "Welcome to NexaCart."
            );

            openLogin();

        } else {

            // REGISTRATION FAILED
            JOptionPane.showMessageDialog(
                    view,
                    result,
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // GOOGLE LOGIN NAVIGATION
    // =====================================

    public void openGoogleLogin() {

        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // LOGIN NAVIGATION
    // =====================================

    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // FULL NAME VALIDATION
    // ONLY LETTERS AND SPACES
    // =====================================

    private void setFullNameValidation() {

        ((AbstractDocument) view.getFullNameField()
                .getDocument()).setDocumentFilter(
                new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text != null && text.matches("[a-zA-Z ]+")) {

                    fb.insertString(offset, text, attr);
                }
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text == null || text.isEmpty()
                        || text.matches("[a-zA-Z ]+")) {

                    fb.replace(offset, length, text, attr);
                }
            }
        });
    }

    // =====================================
    // PHONE NUMBER VALIDATION
    // FIXED +977 PREFIX
    // MAXIMUM 10 DIGITS
    // =====================================

    private void setPhoneNumberValidation() {

        ((AbstractDocument) view.getPhoneNumberField()
                .getDocument()).setDocumentFilter(
                new DocumentFilter() {

            private final String PREFIX = "+977 ";

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text == null || !text.matches("[0-9]+")) {
                    return;
                }

                // PROTECT PREFIX
                if (offset < PREFIX.length()) {
                    return;
                }

                int currentDigits =
                        fb.getDocument().getLength()
                        - PREFIX.length();

                // MAXIMUM 10 DIGITS
                if (currentDigits + text.length() <= 10) {

                    fb.insertString(offset, text, attr);
                }
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                // PROTECT PREFIX
                if (offset < PREFIX.length()) {
                    return;
                }

                if (text == null) {
                    text = "";
                }

                // ONLY NUMBERS ALLOWED
                if (!text.matches("[0-9]*")) {
                    return;
                }

                int currentDigits =
                        fb.getDocument().getLength()
                        - PREFIX.length();

                int selectedDigits = Math.min(
                        length,
                        Math.max(
                                0,
                                currentDigits
                                - (offset - PREFIX.length())
                        )
                );

                // MAXIMUM 10 DIGITS
                if (currentDigits - selectedDigits
                        + text.length() <= 10) {

                    fb.replace(offset, length, text, attr);
                }
            }

            @Override
            public void remove(
                    FilterBypass fb,
                    int offset,
                    int length)
                    throws BadLocationException {

                // PREFIX CANNOT BE DELETED
                if (offset >= PREFIX.length()) {

                    fb.remove(offset, length);
                }
            }
        });

        view.getPhoneNumberField().setCaretPosition(5);
    }
}
