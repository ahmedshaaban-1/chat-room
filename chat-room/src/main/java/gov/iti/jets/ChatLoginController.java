package gov.iti.jets;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ChatLoginController implements Initializable {
  @FXML
  private Parent root;
  @FXML
  private TextField nameField;
  @FXML
  private Button yallaButton;
  @FXML
  private Label messageLabel;
  @FXML
  private ImageView picView;
  @FXML
  private Button choosePicButton;

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    root.getStylesheets()
        .add(getClass()
            .getResource("/styles/mainStyle.css")
            .toExternalForm());
  }

  @FXML
  private void handleYalla() {
    if (nameField.getText().isEmpty()) {
      messageLabel.setText("Please Enter Your Name!!!!");
      return;
    }

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ChatRoom.fxml"));
      Parent root = loader.load();

      ChatRoomController controller = loader.getController();
      controller.initData(nameField.getText(), picView.getImage());

      Stage stage = (Stage) yallaButton.getScene().getWindow();
      stage.setScene(new Scene(root));
    } catch (IOException e) {
      System.out.println(e.getMessage());
    }
  }

  @FXML
  private void handleChoosePic() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Choose Your Picture");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

    File imageFile = chooser.showOpenDialog(choosePicButton.getScene().getWindow());

    if (imageFile != null) {
      picView.setImage(new Image(imageFile.toURI().toString()));
    }
  }
}
