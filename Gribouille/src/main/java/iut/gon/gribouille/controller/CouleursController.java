package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CouleursController implements Initializable {
	
	@FXML
	public VBox vbox;
	
	@FXML
	public Rectangle rectangle1;
	
	@FXML
	public Rectangle rectangle2;
	
	@FXML
	public Rectangle rectangle3;
	
	@FXML
	public Rectangle rectangle4;
	
	@FXML
	public Rectangle rectangle5;
	
	@FXML
	public Rectangle rectangle6;
	
	@FXML
	public Rectangle rectangle7;
	
	@FXML
	public Rectangle rectangle8;
	
	@FXML
	public ColorPicker colorpicker;
	
	private Controller controller;
	
	public void setController(Controller controller) {
		this.controller = controller;
		controller.couleur.bindBidirectional(colorpicker.valueProperty());
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		vbox.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
			if (event.getTarget() instanceof Rectangle) {
				Rectangle rect = (Rectangle) event.getTarget();
				controller.setCouleur((Color) rect.getFill());
			}
		});
		
	}
	
	public void setCouleur(Color couleur) {
		controller.dessinPartieController.canvas.getGraphicsContext2D().setStroke(couleur);
	}

}
