module com.aradsahabi.adventuregamefinal {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.aradsahabi.adventuregamefinal to javafx.fxml;
    exports com.aradsahabi.adventuregamefinal;
}