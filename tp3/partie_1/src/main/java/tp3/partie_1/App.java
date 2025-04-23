package tp3.partie_1;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
    	GrilleModel grillModel = new GrilleModel();
    	GrilleController grille = new GrilleController(grillModel);
        scene = new Scene(loadFXML("GrilleControlleur", grille), 640, 480);
        stage.setScene(scene);
        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
        	switch (event.getText()) {
        	case "1" : grillModel.setCase(2,0, "Touche"); break; // en bas à gauche
        	case "2" : grillModel.setCase(2,1,"Touche"); break;
        	case "3" : grillModel.setCase(2,2,"Touche"); break;
        	case "4" : grillModel.setCase(1,0, "Touche"); break;
        	case "5" : grillModel.setCase(1,1, "Touche"); break;
        	case "6" : grillModel.setCase(1,2, "Touche"); break;
        	case "7" : grillModel.setCase(0,0, "Touche"); break;
        	case "8" : grillModel.setCase(0,1,"Touche" ); break;
        	case "9" : grillModel.setCase(0,2, "Touche"); break;}
        	});
        stage.show();
    }

    private static Parent loadFXML(String fxml,GrilleController grille) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        fxmlLoader.setController(grille);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}