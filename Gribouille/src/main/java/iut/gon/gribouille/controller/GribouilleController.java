package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.Dialogues;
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
	
	public final SimpleDoubleProperty prevY = new SimpleDoubleProperty();
	public final SimpleDoubleProperty prevX = new SimpleDoubleProperty();
	
	public Trace trace;
	
	public Dessin dessin;
	
	private final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<>(Color.BLACK);
	
	private final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
	
	@FXML
	private MenusController menusPartieController;
	
	@FXML
	private StatutController statutPartieController;
	
	@FXML
	private DessinController dessinPartieController;
	
	@FXML
	private CouleursController couleursPartieController;
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		couleursPartieController.setController(this);
		menusPartieController.setController(this);
		statutPartieController.setController(this);
		dessinPartieController.setController(this);
		
		
		
	}
	
	
	public boolean onQuitter() {
		return Dialogues.confirmation();
	}
	
	public void setDessin(Dessin dessin) {
		this.dessin = dessin;
	}
	
	public void onMousePress(MouseEvent event) {
		trace = new Trace(1,"black",event.getX(),event.getY());
		prevY.set(event.getY());
		prevX.set(event.getX());
		dessin.addFigure(trace);
	}
	
	public void onMouseMove(MouseEvent event) {
		prevY.set(event.getY());
		prevX.set(event.getX());
	}
	
	public void onMouseDrag(MouseEvent event) {
		trace.addPoint(event.getX(),event.getY());
		prevY.set(event.getY());
		prevX.set(event.getX());
		dessinPartieController.canvas.getGraphicsContext2D().strokeLine(trace.getPoints().get(trace.getPoints().size()-2).getX(), trace.getPoints().get(trace.getPoints().size()-2).getY(), event.getX(), event.getY());
	}
}
