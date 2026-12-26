
package controller;

import model.LiveChatModel;
import model.User;
import model.UserSession;
import view.Livechat_S;
import view.Settingforuser;

import javax.swing.JOptionPane;

public class LiveChatController {

    private final Livechat_S view;
    private final LiveChatModel model;

    public LiveChatController(Livechat_S view) {

        this.view = view;
        this.model = new LiveChatModel();

        User user = UserSession.getCurrentUser();

        if (user != null) {
            view.displayWelcome(user.getFullName());
        } else {
            view.displayWelcome("Customer");
        }

        view.getSendButton().addActionListener(e -> sendMessage());

        view.getMessageInputField().addActionListener(e -> sendMessage());

        view.getBackButton().addActionListener(e -> goBack());
    }

    private void sendMessage() {

        String message = view.getMessage();

        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your question."
            );
            return;
        }

        String answer = model.getAnswer(message);

        view.displayAnswer(answer);

        view.clearMessage();
    }

    private void goBack() {
        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
