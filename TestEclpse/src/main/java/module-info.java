module TestEclipse {
    requires javafx.controls;
    requires javafx.fxml;

    opens TestEclipse to javafx.fxml;
    exports TestEclipse;
}
