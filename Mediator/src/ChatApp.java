import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;



public class ChatApp extends Application {
    private ChatMediator mediator = new ChatMediatorImpl();

    @Override
    public void start(Stage primaryStage) {
        createClientWindow("Pekka");
        createClientWindow("Jukka");
        createClientWindow("Sini");
    }

    private void createClientWindow(String username) {
        Stage stage = new Stage();
        stage.setTitle(username + "'s Chat");

        TextArea messageArea = new TextArea();
        messageArea.setEditable(false);

        TextField messageField = new TextField();
        TextField recipientField = new TextField();
        recipientField.setPromptText("Recipient");

        Button sendButton = new Button("Send");

        ChatClient client = new ChatClient(username, mediator, messageArea);

        sendButton.setOnAction(e -> {
            String message = messageField.getText();
            String recipient = recipientField.getText();

            client.sendMessage(message, recipient);

            messageArea.appendText(">" + username + " to " + recipient + ": " +  message + "\n");
            messageField.clear();
        });

        VBox layout = new VBox(10, messageArea, recipientField,messageField,sendButton);
        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout, 300,300);
        stage.setScene(scene);
        stage.show();
    }
}
