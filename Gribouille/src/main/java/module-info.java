module iut.gon.Gribouille {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;

    opens iut.gon.gribouille to javafx.fxml;
    exports iut.gon.gribouille;
}
