
package controller;

import model.FeedbackModel;
import view.FeedbackFrame;
import javax.swing.JOptionPane;

public class FeedbackController {

    private final FeedbackFrame view;
    private final FeedbackModel model;

    public FeedbackController(FeedbackFrame view) {

        this.view = view;
        this.model = new FeedbackModel();

        view.getSubmitButton().addActionListener(e -> submitFeedback());

        view.getCancelButton().addActionListener(e -> view.dispose());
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

            view.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    model.getErrorMessage(),
                    "Feedback",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
