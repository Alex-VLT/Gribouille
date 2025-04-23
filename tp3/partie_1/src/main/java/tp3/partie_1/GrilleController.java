package tp3.partie_1;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.text.TextAlignment;

public class GrilleController implements Initializable{
	private @FXML GridPane grille;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		grille.setStyle("-fx-background-color: seashell");
		
		for (int i = 0;i<3;i++) {
			for (int j = 0; j < 3;j++) {
				Label ajout = new Label("Bonjour je suis");
				ajout.setMaxSize(1000, 1000);
				ajout.setAlignment(Pos.CENTER);
				ajout.setTextAlignment(TextAlignment.CENTER);
				ajout.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<>(){
					@Override
					public void handle(MouseEvent event) {
						ajout.setText("Bonjour");}
				});
				grille.add(ajout, i, j);
			}
		}
	}
}
