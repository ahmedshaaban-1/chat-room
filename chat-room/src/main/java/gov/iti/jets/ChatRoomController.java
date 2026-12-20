package gov.iti.jets;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class ChatRoomController implements Initializable {
  private String username;

  @FXML
  private Parent root;
  @FXML
  private ImageView profileView;
  @FXML
  private Label nameLabel;
  @FXML
  private VBox messagesBox;
  @FXML
  private TextField messageField;

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    root.getStylesheets()
        .add(getClass()
            .getResource("/styles/mainStyle.css")
            .toExternalForm());

    root.getStylesheets()
        .add(getClass()
            .getResource("/styles/message.css")
            .toExternalForm());
  }

  public void initData(String name, Image image) {
    this.username = name;
    nameLabel.setText(name);
    if (image != null) {
      profileView.setImage(image);
    }
  }

  @FXML
  private void handleSend() {
    String text = messageField.getText().trim();

    if (text.isEmpty()) {
      return;
    }

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Message.fxml"));
      Parent message = loader.load();

      MessageController controller = loader.getController();

      controller.configureMessage(username, text, profileView.getImage(), true);

      messagesBox.getChildren().add(message);

      messageField.clear();
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }
}
