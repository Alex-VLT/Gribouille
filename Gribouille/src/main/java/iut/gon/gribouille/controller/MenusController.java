package iut.gon.gribouille.controller;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.stage.FileChooser;

public class MenusController implements Initializable{
	
	@FXML
	private RadioMenuItem etoile;
	
	@FXML
	private RadioMenuItem crayon;
	
	@FXML
	private ToggleGroup outils;
	
	@FXML
	private ToggleGroup épaisseur;
	
	@FXML
	private RadioMenuItem epaisseur1;

	@FXML
	private RadioMenuItem epaisseur2;

	@FXML
	private RadioMenuItem epaisseur3;

	@FXML
	private RadioMenuItem epaisseur4;

	@FXML
	private RadioMenuItem epaisseur5;

	@FXML
	private RadioMenuItem epaisseur6;

	@FXML
	private RadioMenuItem epaisseur7;

	@FXML
	private RadioMenuItem epaisseur8;

	@FXML
	private RadioMenuItem epaisseur9;

	
	private Controller controller;
	
	public void setController(Controller controller) {
		this.controller = controller;
	}
	
	public void onQuitter() {
		if (controller.onQuitter()) {
			Platform.exit();
		};
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		outils.selectedToggleProperty().addListener(new ChangeListener<Toggle>() { // pour savoir faire un changeListener j'ai vu la ligne sur internet
			@Override
			public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
				if (newValue == crayon) {
					controller.onCrayon();
				}
				else if (newValue == etoile) {
					controller.onEtoile();
				}
			}
		});
		épaisseur.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {

			@Override
			public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
				int epaisseur = Integer.parseInt(((MenuItem) newValue).getText());
		        controller.setEpaisseur(epaisseur);
			}
		});
	}
	
	public void sauvegarder() throws Exception {
		FileChooser file = new FileChooser();
		File fichier = file.showSaveDialog(null);
		if (fichier != null) {
			controller.dessin.setNomDuFichier(fichier.getName());
			controller.dessin.sauveSous(fichier.getAbsolutePath());
		}
		else { 
			throw new Exception();
		}
		
	}
	
	public void charger() throws Exception {
		FileChooser file = new FileChooser();
		File fichier = file.showOpenDialog(null);
		
		if (fichier != null) {
			controller.dessinPartieController.efface();
			controller.dessin.getFigures().clear();
			controller.dessin.charge(fichier.getAbsolutePath());
			controller.dessinPartieController.redessine();
		}
		else {
			throw new Exception();
		}
		
	}
	
	public void effacer() {
		controller.dessinPartieController.efface();
		controller.dessin.getFigures().clear();
	}

}
