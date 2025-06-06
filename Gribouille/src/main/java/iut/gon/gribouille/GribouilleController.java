package iut.gon.gribouille;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class GribouilleController implements Initializable {
	
	private double prevX;
	private double prevY;
	
	@FXML
	private Label y;
	
	@FXML
	private Label x;
	
	@FXML
	private Label epaisseur;
	
	@FXML
	private Pane pane;
	
	@FXML
	private Canvas canvas;
	
	@FXML
	private ColorPicker colorpicker;
	
	@FXML
	private Rectangle rectangle1;
	
	@FXML
	private Rectangle rectangle2;
	
	@FXML
	private Rectangle rectangle3;
	
	@FXML
	private Rectangle rectangle4;
	
	@FXML
	private Rectangle rectangle5;
	
	@FXML
	private Rectangle rectangle6;
	
	@FXML
	private Rectangle rectangle7;
	
	@FXML
	private Rectangle rectangle8;
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		canvas.widthProperty().bind(pane.widthProperty());
		canvas.heightProperty().bind(pane.heightProperty());
	}
	
	public void onMousePressed(MouseEvent event) {
		prevX = event.getX();
    	prevY = event.getY();
	}
	
	public void onMouseDragged(MouseEvent event) {        	
		canvas.getGraphicsContext2D().strokeLine(prevX, prevY, event.getX(), event.getY());
        prevY = event.getY();
        prevX = event.getX();
	}

}
