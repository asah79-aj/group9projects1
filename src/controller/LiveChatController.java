
package controller;

import model.LiveChatModel;
import model.User;
import model.UserSession;
import view.Livechat_S;
import view.Settingforuser;

import javax.swing.JOptionPane;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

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

        // SEND BUTTON
        view.getSendButton().addActionListener(e -> sendMessage());

        // PRESS ENTER TO SEND MESSAGE
        view.getMessageInputField().addKeyListener(
            new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER
                            && !e.isShiftDown()) {
                        e.consume();
                        sendMessage();
                    }
                }
            }
        );

        // BACK BUTTON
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
