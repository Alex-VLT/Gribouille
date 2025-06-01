package iut.gon.gribouille;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

import iut.gon.gribouille.Dialogues;

/**
 * JavaFX App
 */
public class App extends Application {
	private double prevX;
	private double prevY;

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        stage.setScene(scene);
        stage.show();
        Canvas dessin = (Canvas) scene.lookup("canvas");
        dessin.addEventHandler(MouseEvent.MOUSE_PRESSED, event -> {
        	prevX = event.getSceneX();
        	prevY = event.getSceneY();
        });
        dessin.addEventHandler(MouseEvent.MOUSE_DRAGGED, event -> {
        	dessin.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
        });
        stage.setOnCloseRequest(event -> {
        	if (!Dialogues.confirmation()) {
        		event.consume();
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