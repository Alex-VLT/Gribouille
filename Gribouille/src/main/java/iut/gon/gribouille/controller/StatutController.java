package iut.gon.gribouille.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatutController {
	@FXML
	public Label y;
	
	@FXML
	public Label x;
	
	@FXML
	public Label labelEpaisseur;
	
	private GribouilleController controller;
	
	public void setController(GribouilleController controller) {
		this.controller = controller;
	}

}
