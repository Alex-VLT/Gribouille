package iut.gon.tp4;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.lang.ModuleLayer.Controller;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class MenusController {
	private GrilleModel modele;
	private Scores table;
	private @FXML GridPane grille;


	@FXML
	  public void onMenuNouvelle(ActionEvent evt) {
	    modele.nouvellePartie();
	  }
	  
	  @FXML
	  public void onMenuTable(ActionEvent evt) throws IOException {
		  FXMLLoader FXML = new FXMLLoader(Scores.class.getResource("table.fxml"));
		  FXML.load();
		  TableController control = FXML.getController();
		  control.setScores(this.table);
		  Parent root = FXML.getRoot();
		  grille.getScene().setRoot(root);
	  }

	  @FXML
	  public void onMenuQuitter(ActionEvent evt) {
	    Platform.exit();
	  }
	  
	  public void setParams(GrilleModel modele,Scores table,GridPane grille) {
		  this.modele = modele;
		  this.table = table;
		  this.grille = grille;
		  
	  }
}
