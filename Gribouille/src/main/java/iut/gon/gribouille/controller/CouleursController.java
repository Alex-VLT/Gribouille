package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.shape.Rectangle;

public class CouleursController implements Initializable {
	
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
	
	private GribouilleController controller;
	
	public void setController(GribouilleController controller) {
		this.controller = controller;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}

}
