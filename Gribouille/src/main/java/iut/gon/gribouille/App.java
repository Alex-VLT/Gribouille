package iut.gon.gribouille;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

import java.io.IOException;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.controller.GribouilleController;
import iut.gon.gribouille.modele.Dessin;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double prevY;
    private double prevX;
    
    private GribouilleController controller;

    @Override
    public void start(Stage stage) throws IOException {
    	FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("CadreGribouille.fxml"));
    	Parent root = fxmlLoader.load();
    	scene = new Scene(root,640,480);
    	controller = fxmlLoader.getController();
    	
        Dessin dessin = new Dessin();
        controller.setDessin(dessin);
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
        	if (!Dialogues.confirmation()) {
        		event.consume();
        	}
        });
        stage.titleProperty().bind(dessin.nomDuFichierProperty());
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