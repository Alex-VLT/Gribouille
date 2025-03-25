module iut.gon.Gribouille {
    requires javafx.controls;
    requires javafx.fxml;

    opens iut.gon.Gribouille to javafx.fxml;
    exports iut.gon.Gribouille;
}
