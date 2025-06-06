package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import iut.gon.gribouille.outil.Outil;
import iut.gon.gribouille.outil.OutilCrayon;
import iut.gon.gribouille.outil.OutilEtoile;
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

public class Controller implements Initializable {
	
	public final SimpleDoubleProperty prevY = new SimpleDoubleProperty();
	public final SimpleDoubleProperty prevX = new SimpleDoubleProperty();
	
	public Dessin dessin;
	
	public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<>(Color.BLACK);
	
	public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
	
	@FXML
	public MenusController menusPartieController;
	
	@FXML
	public StatutController statutPartieController;
	
	@FXML
	public DessinController dessinPartieController;
	
	@FXML
	public CouleursController couleursPartieController;
	
	private Outil outilActuelle;
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		couleursPartieController.setController(this);
		menusPartieController.setController(this);
		statutPartieController.setController(this);
		dessinPartieController.setController(this);
		this.onCrayon();
	}
	
	
	public boolean onQuitter() {
		return Dialogues.confirmation();
	}
	
	public void setDessin(Dessin dessin) {
		this.dessin = dessin;
	}
	
	public void onMousePress(MouseEvent event) {
		outilActuelle.onMousePress(event);
	}
	
	public void onMouseMove(MouseEvent event) {
		prevY.set(event.getY());
		prevX.set(event.getX());
	}
	
	public void onMouseDrag(MouseEvent event) {
		outilActuelle.onMouseDrag(event);
	}
	
	public void onCrayon() {
		this.outilActuelle = new OutilCrayon(this);
		statutPartieController.outil.setText("Crayon");
	}
	
	public void onEtoile() {
		this.outilActuelle = new OutilEtoile(this);
		statutPartieController.outil.setText("Etoile");
	}
	
	public void setEpaisseur(int epaisseur) {
		this.epaisseur.set(epaisseur);
		dessinPartieController.setEpaisseur(epaisseur);
	}
	
	public void setCouleur(Color couleur) {
		this.couleur.set(couleur);
		this.couleursPartieController.setCouleur(couleur);
	}
}
