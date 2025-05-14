package fr.unicaen.iut.tp5;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application{

	private BorderPane contenu;

	  @Override
	  public void start(Stage stage) throws IOException {
	    FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("Application.fxml"));
	    contenu = fxmlLoader.load();
	    Scene scene = new Scene(contenu);
	    stage.setScene(scene);
	    stage.show();
	  }

	
	public static void main(String[] args) {
		launch();
	}

}
