package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;

public class MenusController implements Initializable{
	
	@FXML
	private RadioMenuItem etoile;
	
	@FXML
	private RadioMenuItem crayon;
	
	@FXML
	private ToggleGroup outils;
	
	private Controller controller;
	
	public void setController(Controller controller) {
		this.controller = controller;
	}
	
	public void onQuitter() {
		if (controller.onQuitter()) {
			Platform.exit();
		};
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		outils.selectedToggleProperty().addListener(new ChangeListener<Toggle>() { // pour savoir faire un changeListener j'ai vu la ligne sur internet
			@Override
			public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
				if (newValue == crayon) {
					controller.onCrayon();
				}
				else if (newValue == etoile) {
					controller.onEtoile();
				}
			}
		});
	}

}
