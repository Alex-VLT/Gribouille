package iut.gon.gribouille;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

import java.io.IOException;

import iut.gon.gribouille.Dialogues;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double prevY;
    private double prevX;
    

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
        	if (!Dialogues.confirmation()) {
        		event.consume();
        	}
        });
        Canvas dessin = (Canvas) scene.lookup("Canvas");
        dessin.addEventHandler(MouseEvent.MOUSE_PRESSED, event -> {
        	prevX = event.getX();
        	prevY = event.getY();
        });
        dessin.addEventHandler(MouseEvent.MOUSE_DRAGGED, event -> {
        	dessin.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
        	prevY = event.getY();
        	prevX = event.getX();
        });
        Pane pane = (Pane) dessin.getParent();
        pane.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
        	if (event.getButton() == MouseButton.SECONDARY) {
        		Circle cercle = new Circle(5);
        		cercle.setCenterY(event.getY());
        		cercle.setCenterX(event.getX());
        		cercle.setMouseTransparent(true);
        		pane.getChildren().add(cercle);
        	}
        });
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}