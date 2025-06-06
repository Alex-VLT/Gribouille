package iut.gon.gribouille.controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

public class DessinController {
	
	@FXML
	public Pane pane;
	
	@FXML
	public Canvas canvas;
	
	private GribouilleController controller;
	
	public void setController(GribouilleController controller) {
		this.controller = controller;
	}
}
