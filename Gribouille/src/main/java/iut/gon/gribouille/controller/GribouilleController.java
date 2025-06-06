package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class GribouilleController implements Initializable {
	
	private final SimpleDoubleProperty prevY = new SimpleDoubleProperty();
	private final SimpleDoubleProperty prevX = new SimpleDoubleProperty();
	
	private Trace trace;
	
	private Dessin dessin;
	
	private final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<>(Color.BLACK);
	
	private final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
	
	@FXML
	private MenusController menusController;
	
	@FXML
	private StatutController statutController;
	
	@FXML
	private DessinController dessinController;
	
	@FXML
	private CouleursController couleursController;
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		couleursController.setController(this);
		menusController.setController(this);
		statutController.setController(this);
		dessinController.setController(this);
		canvas.widthProperty().bind(pane.widthProperty());
		canvas.heightProperty().bind(pane.heightProperty());
		canvas.widthProperty().addListener((obs, oldVal, newVal) -> {
			for(Figure figure : dessin.getFigures()) {
				for (int i = 1; i < figure.getPoints().size(); i++) {
					canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i-1).getX(), figure.getPoints().get(i-1).getY(), figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY());
				}
			}
		});
		canvas.heightProperty().addListener((obs, oldVal, newVal) -> {
			for(Figure figure : dessin.getFigures()) {
				for (int i = 1; i < figure.getPoints().size(); i++) {
					canvas.getGraphicsContext2D().strokeLine(figure.getPoints().get(i-1).getX(), figure.getPoints().get(i-1).getY(), figure.getPoints().get(i).getX(), figure.getPoints().get(i).getY());
				}
			}
		});
		x.textProperty().bind(prevX.asString());
		y.textProperty().bind(prevY.asString());
	}
	
	public void onMousePressed(MouseEvent event) {
		trace = new Trace(1,"black",event.getX(),event.getY());
		prevY.set(event.getY());
		prevX.set(event.getX());
		dessin.addFigure(trace);
	}
	
	public void onMouseDragged(MouseEvent event) {
		trace.addPoint(event.getX(),event.getY());
		prevY.set(event.getY());
		prevX.set(event.getX());
		canvas.getGraphicsContext2D().strokeLine(trace.getPoints().get(trace.getPoints().size()-2).getX(), trace.getPoints().get(trace.getPoints().size()-2).getY(), event.getX(), event.getY());
	}
	
	public void onMouseMoved(MouseEvent event) {
		prevY.set(event.getY());
		prevX.set(event.getX());
	}
	
	public void setDessin(Dessin dessin) {
		this.dessin = dessin;
	}

}
