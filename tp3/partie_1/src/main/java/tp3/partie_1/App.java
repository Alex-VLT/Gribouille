package tp3.partie_1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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