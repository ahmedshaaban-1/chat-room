module gov.iti.jets.chatRoom {
  requires javafx.controls;
  requires javafx.base;
  requires javafx.fxml;

  opens gov.iti.jets to javafx.fxml;

  exports gov.iti.jets;
}
