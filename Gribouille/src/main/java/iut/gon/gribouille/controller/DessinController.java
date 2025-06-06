package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Figure;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class DessinController implements Initializable {
	
	@FXML
	public Pane pane;
	
	@FXML
	public Canvas canvas;
	
	private Controller controller;
	
	public void setController(Controller controller) {
		this.controller = controller;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		canvas.widthProperty().bind(pane.widthProperty());
		canvas.heightProperty().bind(pane.heightProperty());
		canvas.widthProperty().addListener((obs, oldVal, newVal) -> {
			for(Figure figure : controller.dessin.getFigures()) {
				Color couleur = Color.web(figure.getCouleur());
				canvas.getGraphicsContext2D().setStroke(couleur);
				for (int i = 1; i < figure.getPoints().size(); i++) {
					canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i-1).getX(), figure.getPoints().get(i-1).getY(), figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY());
				}
			}
		});
		canvas.heightProperty().addListener((obs, oldVal, newVal) -> {
			for(Figure figure : controller.dessin.getFigures()) {
				Color couleur = Color.web(figure.getCouleur());
				canvas.getGraphicsContext2D().setStroke(couleur);
				for (int i = 1; i < figure.getPoints().size(); i++) {
					canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i-1).getX(), figure.getPoints().get(i-1).getY(), figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY());
				}
			}
		});
	}
	
	public void efface() {
		canvas.getGraphicsContext2D().clearRect(0, 0, 0, 0);
	}
	
	public void trace(int x1,int y1,int x2, int y2) {
		canvas.getGraphicsContext2D().strokeLine(x1, y1, x2, y2);
	}
	
	public void onMousePress(MouseEvent event) {
		controller.onMousePress(event);
	}
	
	public void onMouseMove(MouseEvent event) {
		controller.onMouseMove(event);
	}
	
	public void onMouseDrag(MouseEvent event) {
		controller.onMouseDrag(event);
	}
	
	public void setEpaisseur(int epaisseur) {
		canvas.getGraphicsContext2D().setLineWidth(epaisseur);
	}
}
