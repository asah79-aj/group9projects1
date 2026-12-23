
package controller;

import model.ForgotPasswordModel;

import view.Forgetpasswordwithphonenumberfram;
import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Verifycodewithphonenumberfram;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class ForgotPasswordPhoneController {

    private final Forgetpasswordwithphonenumberfram view;
    private final ForgotPasswordModel forgotPasswordModel;

    private static final String PREFIX = "+977 ";

    public ForgotPasswordPhoneController(
            Forgetpasswordwithphonenumberfram view) {

        this.view = view;
        this.forgotPasswordModel = new ForgotPasswordModel();

        setupPhoneNumberValidation();
    }

    // Open Login page
    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    // Open Email recovery page
    public void openEmailRecovery() {

        new ForgotpasswordwithemailFram().setVisible(true);
        view.dispose();
    }

    // Select Phone recovery
    public void selectPhoneRecovery() {

        view.getPhoneNumberField().setEditable(true);
        view.getPhoneNumberField().setText(PREFIX);
        view.getPhoneNumberField().setCaretPosition(PREFIX.length());
        view.getPhoneNumberField().requestFocusInWindow();
    }

    // Phone number validation
    private void setupPhoneNumberValidation() {

        JTextField field = view.getPhoneNumberField();

        ((AbstractDocument) field.getDocument())
                .setDocumentFilter(new DocumentFilter() {

            @Override
            public void replace(FilterBypass fb, int offset,
                    int length, String text, AttributeSet attr)
                    throws BadLocationException {

                String current = fb.getDocument().getText(
                        0, fb.getDocument().getLength());

                String newText = new StringBuilder(current)
                        .replace(offset, offset + length,
                                text == null ? "" : text)
                        .toString();

                if (!newText.startsWith(PREFIX)) {
                    return;
                }

                String digits = newText.substring(PREFIX.length());

                if (digits.matches("[0-9]{0,10}")) {
                    fb.replace(0, fb.getDocument().getLength(),
                            newText, attr);
                }
            }

            @Override
            public void insertString(FilterBypass fb, int offset,
                    String text, AttributeSet attr)
                    throws BadLocationException {

                replace(fb, offset, 0, text, attr);
            }

            @Override
            public void remove(FilterBypass fb, int offset, int length)
                    throws BadLocationException {

                if (offset < PREFIX.length()) {
                    return;
                }

                fb.remove(offset, length);
            }
        });

        field.setText(PREFIX);
        field.setCaretPosition(PREFIX.length());
    }

    // Send phone OTP
    public void sendCode() {

        String phone = view.getPhoneNumberField().getText()
                .replace("+977", "")
                .replaceAll("[^0-9]", "")
                .trim();

        if (!phone.matches("[0-9]{10}")) {

            JOptionPane.showMessageDialog(view,
                    "Please enter a valid 10-digit Nepal phone number!");
            return;
        }

        // Check registered phone through Model
        if (!forgotPasswordModel.phoneExists(phone)) {

            JOptionPane.showMessageDialog(view,
                    "This phone number is not registered!");
            return;
        }

        // Generate phone OTP
        String otp = PasswordResetSession.generatePhoneOTP(phone);

        JOptionPane.showMessageDialog(view,
                "Your demo OTP is: " + otp
                + "\nThis code expires in 5 minutes.");

        new Verifycodewithphonenumberfram().setVisible(true);
        view.dispose();
    }
}
