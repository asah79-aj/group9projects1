
package controller;

import model.VerifyPhoneOTPModel;
import model.PasswordResetSession;

import view.Verifycodewithphonenumberfram;
import view.Createnewpasswordfram;
import view.Forgetpasswordwithphonenumberfram;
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

public class VerifyPhoneOTPController {

    private final Verifycodewithphonenumberfram view;
    private final VerifyPhoneOTPModel model;

    public VerifyPhoneOTPController(
            Verifycodewithphonenumberfram view) {

        this.view = view;
        this.model = new VerifyPhoneOTPModel();

        setupOTPFields();

        // DISPLAY PHONE NUMBER
        String phone = model.getPhone();

        if (phone != null) {
            view.setPhoneMessage(phone);
        }
    }

    // =====================================
    // CONFIGURE OTP FIELDS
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

            // SELECT DIGIT ON FOCUS
            field.addFocusListener(new FocusAdapter() {

                @Override
                public void focusGained(FocusEvent e) {

                    field.selectAll();
                }
            });

            // AUTOMATIC FIELD MOVEMENT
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

        // FIRST FIELD FOCUS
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
                    "Phone OTP verified successfully!"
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
    // RESEND DEMO OTP
    // =====================================

    public void resendCode() {

        if (model.getPhone() == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your phone number again."
            );

            return;
        }

        String otp = model.resendOTP();

        if (otp != null) {

            view.clearOTPFields();

            JOptionPane.showMessageDialog(
                    view,
                    "Your new demo OTP is: " + otp
                    + "\nThis code expires in 5 minutes."
            );

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to generate a new OTP.",
                    "OTP Generation Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // CHANGE PHONE NUMBER
    // =====================================

    public void changePhoneNumber() {

        new Forgetpasswordwithphonenumberfram().setVisible(true);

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
