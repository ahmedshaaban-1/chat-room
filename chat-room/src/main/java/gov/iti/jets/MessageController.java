package gov.iti.jets;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MessageController {
  @FXML
  private HBox messageContainer;
  @FXML
  private VBox messageBubble;
  @FXML
  private Label messageOwner;
  @FXML
  private HBox messageRow;
  @FXML
  private ImageView messagePicView;
  @FXML
  private Label messageText;

  public void configureMessage(String owner, String text, Image image, boolean sentByMe) {
    messageOwner.setText(owner);
    messageText.setText(text);
    messagePicView.setImage(image);

    boolean hasImage = image != null;
    messagePicView.setVisible(hasImage);
    messagePicView.setManaged(hasImage);

    messageRow.getChildren().clear();

    messageContainer.getStyleClass().removeAll("sent-message", "received-message");

    if (sentByMe) {
      // sent: text first, picture on the right
      messageRow.getChildren().addAll(messageText, messagePicView);
      messageContainer.getStyleClass().add("sent-message");
    } else {
      // received: picture first, text on the right
      messageRow.getChildren().addAll(messagePicView, messageText);
      messageContainer.getStyleClass().add("received-message");
    }
  }
}
