module vn.edu.patternsdemo {
    requires javafx.controls;
    requires javafx.fxml;

    opens vn.edu.patternsdemo to javafx.fxml;
    exports vn.edu.patternsdemo;
}
