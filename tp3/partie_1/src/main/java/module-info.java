module tp3.partie_1 {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.base;
	requires java.desktop;
	requires javafx.graphics;

    opens tp3.partie_1 to javafx.fxml;
    exports tp3.partie_1;
}
