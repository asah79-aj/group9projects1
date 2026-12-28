
package model;

import dao.FeedbackDAO;

public class FeedbackModel {

    private final FeedbackDAO feedbackDAO;
    private String errorMessage;

    public FeedbackModel() {
        feedbackDAO = new FeedbackDAO();
    }

    public boolean submitFeedback(String name, String type, String message) {

        errorMessage = null;

        if (name == null || name.trim().isEmpty()
                || type == null || type.trim().isEmpty()
                || message == null || message.trim().isEmpty()) {

            errorMessage = "Please fill in all fields!";
            return false;
        }

        if (!name.trim().matches("[a-zA-Z ]+")) {
            errorMessage = "Please enter a valid name!";
            return false;
        }
        if (!type.equals("Normal")
        && !type.equals("Medium")
        && !type.equals("hard")) {

    errorMessage = "Please select a valid feedback type!";
    return false;
}
        

        boolean saved = feedbackDAO.saveFeedback(
                name.trim(),
                type.trim(),
                message.trim()
        );

        if (!saved) {
            errorMessage = "Unable to submit feedback. Please try again!";
            return false;
        }

        return true;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
