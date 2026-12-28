
package controller;

import model.FeedbackModel;
import model.User;
import model.UserSession;
import view.FeedbackFrame;
import view.Settingforuser;

import javax.swing.JOptionPane;

public class FeedbackController {

    private final FeedbackFrame view;
    private final FeedbackModel model;

    public FeedbackController(FeedbackFrame view) {

        this.view = view;
        this.model = new FeedbackModel();

        // Automatically fill customer name
        User user = UserSession.getCurrentUser();

        if (user != null) {
            view.setCustomerName(user.getFullName());
       } else {
    JOptionPane.showMessageDialog(
        view,
        "Please log in before submitting feedback."
    );
    view.dispose();
    new view.LoginFram().setVisible(true);
    return;
}

        // Submit feedback
        view.getSubmitButton().addActionListener(e -> submitFeedback());

        // Cancel and return to Settings
        view.getCancelButton().addActionListener(e -> goToSettings());
    }

    private void submitFeedback() {

        boolean success = model.submitFeedback(
            view.getCustomerName(),
            view.getFeedbackType(),
            view.getFeedbackText()
        );

        if (success) {

            JOptionPane.showMessageDialog(
                view,
                "Thank you! Your feedback has been submitted successfully."
            );

            goToSettings();

        } else {

            JOptionPane.showMessageDialog(
                view,
                model.getErrorMessage(),
                "Feedback",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void goToSettings() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
