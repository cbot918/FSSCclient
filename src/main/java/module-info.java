module com.yjsoft.fsscclient {
  requires javafx.controls;
  requires javafx.fxml;


  opens com.yjsoft.fsscclient to javafx.fxml;
  exports com.yjsoft.fsscclient;
}