
package controller;

import model.VerifyEmailOTPModel;
import model.PasswordResetSession;

import view.Verifycodeinemailfram;
import view.Createnewpasswordfram;
import view.ForgotpasswordwithemailFram;
import view.LoginFram;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class VerifyEmailOTPController {

    private final Verifycodeinemailfram view;
    private final VerifyEmailOTPModel model;

    public VerifyEmailOTPController(Verifycodeinemailfram view) {

        this.view = view;
        this.model = new VerifyEmailOTPModel();

        setupOTPFields();

        // DISPLAY REGISTERED EMAIL
        String email = model.getEmail();

        if (email != null) {
            view.setEmailMessage(email);
        }
    }

    // =====================================
    // OTP FIELD SETUP
    // SIX DIGITS
    // =====================================

    private void setupOTPFields() {

        JTextField[] fields = view.getOTPFields();

        for (int i = 0; i < fields.length; i++) {

            final int index = i;
            JTextField field = fields[i];

            // ALLOW ONLY ONE DIGIT
            ((AbstractDocument) field.getDocument())
                    .setDocumentFilter(new DocumentFilter() {

                @Override
                public void insertString(
                        FilterBypass fb,
                        int offset,
                        String text,
                        AttributeSet attr)
                        throws BadLocationException {

                    if (text != null
                            && text.matches("[0-9]")
                            && fb.getDocument().getLength() == 0) {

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

                    if (text == null || text.isEmpty()) {

                        fb.replace(offset, length, text, attr);
                        return;
                    }

                    if (text.matches("[0-9]")
                            && (fb.getDocument().getLength() - length) == 0) {

                        fb.replace(offset, length, text, attr);
                    }
                }
            });

            // SELECT DIGIT WHEN FIELD GETS FOCUS
            field.addFocusListener(new FocusAdapter() {

                @Override
                public void focusGained(FocusEvent e) {

                    field.selectAll();
                }
            });

            // AUTOMATIC FIELD NAVIGATION
            field.addKeyListener(new KeyAdapter() {

                @Override
                public void keyReleased(KeyEvent e) {

                    if (field.getText().length() == 1
                            && index < fields.length - 1) {

                        fields[index + 1].requestFocusInWindow();
                    }
                }

                @Override
                public void keyPressed(KeyEvent e) {

                    if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE
                            && field.getText().isEmpty()
                            && index > 0) {

                        fields[index - 1].requestFocusInWindow();
                    }
                }
            });
        }

        // FIRST OTP FIELD FOCUS
        if (fields.length > 0) {

            fields[0].requestFocusInWindow();
        }
    }

    // =====================================
    // VERIFY OTP
    // =====================================

    public void verifyCode() {

        String enteredOTP = view.getEnteredOTP();

        // CHECK SIX DIGITS
        if (enteredOTP == null
                || !enteredOTP.matches("[0-9]{6}")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter all 6 digits!"
            );

            return;
        }

        // VERIFY THROUGH MODEL
        if (model.verifyOTP(enteredOTP)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Email OTP verified successfully!"
            );

            new Createnewpasswordfram().setVisible(true);

            view.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Invalid or expired OTP. Please try again.",
                    "OTP Verification Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // RESEND OTP
    // =====================================

    public void resendCode() {

        if (model.getEmail() == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email again."
            );

            return;
        }

        boolean sent = model.resendOTP();

        if (sent) {

            view.clearOTPFields();

            JOptionPane.showMessageDialog(
                    view,
                    "A new verification code has been sent to your email."
                    + "\nThe previous code is no longer valid."
            );

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to resend the code."
                    + "\nPlease check your internet connection and try again.",
                    "Resend Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // CHANGE EMAIL
    // =====================================

    public void changeEmail() {

        new ForgotpasswordwithemailFram().setVisible(true);

        view.dispose();
    }

    // =====================================
    // BACK TO LOGIN
    // =====================================

    public void openLogin() {

        PasswordResetSession.clear();

        new LoginFram().setVisible(true);

        view.dispose();
    }
}
