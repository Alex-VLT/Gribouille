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
		if (dessin.getEstModifie()) {
			return Dialogues.confirmationSauvegarder(this);
		}
		else {
			return Dialogues.confirmation();
		}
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
	
	public void onKeyPressed(String texte) {
		texte = texte.toUpperCase();
		System.out.println(texte);
		switch (texte) {
		case "C":
			this.onCrayon();
			break;
		case "E":
			this.onEtoile();
			break;
		case "1":
			this.setEpaisseur(1);
			break;
		case "2":
			this.setEpaisseur(2);
			break;
		case "3":
			this.setEpaisseur(3);
			break;
		case "4":
			this.setEpaisseur(4);
			break;
		case "5":
			this.setEpaisseur(5);
			break;
		case "6":
			this.setEpaisseur(6);
			break;
		case "7":
			this.setEpaisseur(7);
			break;
		case "8":
			this.setEpaisseur(8);
			break;
		case "9":
			this.setEpaisseur(9);
			break;
		case "B":
			this.setCouleur(Color.BLACK);
			break;
		case "Y":
			this.setCouleur(Color.YELLOW);
			break;
		case "P":
			this.setCouleur(Color.PINK);
			break;
		case "W":
			this.setCouleur(Color.WHITE);
			break;
		case "R":
			this.setCouleur(Color.RED);
			break;
		case "G":
			this.setCouleur(Color.GREEN);
			break;
		}
	}
}
