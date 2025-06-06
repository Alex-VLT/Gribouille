module iut.gon.Gribouille {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.base;

    opens iut.gon.gribouille to javafx.fxml;
    opens iut.gon.gribouille.controller to javafx.fxml;
    exports iut.gon.gribouille;
}
