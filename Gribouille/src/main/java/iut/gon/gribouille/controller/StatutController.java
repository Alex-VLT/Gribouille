package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class StatutController implements Initializable{
	@FXML
	public Label y;
	
	@FXML
	public Label x;
	
	@FXML
	public Label labelEpaisseur;
	
	private Controller controller;
	
	@FXML
	public Label outil;
	
	public void setController(Controller controller) {
		this.controller = controller;
		x.textProperty().bind(controller.prevX.asString());
		y.textProperty().bind(controller.prevY.asString());
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}

}
