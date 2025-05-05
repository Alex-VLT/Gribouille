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

public class GrilleController implements Initializable {

  private GrilleModel modele;
  private Scores table;

  public GrilleController() {
    this.modele =  new GrilleModel();
  }
  
  public GrilleController(Scores score) {
	  this.modele = new GrilleModel();
	  this.table = score;
  }

  private @FXML GridPane grille;
  private @FXML HBox statut;
  private @FXML Label joueur;

  private Label[][] contenu = new Label[3][3];


  @Override
  public void initialize(URL location, ResourceBundle resources) {
    grille.setStyle("-fx-background-color: seashell");
    for (int l=0; l<3; ++l)
      for (int c=0; c<3; ++c) {
        Label label =new Label();
        label.textProperty().bind(modele.getCase(l,c));
        grille.add(label, c, l);
        int lg = l;
        int col = c;
        label.setOnMouseClicked(event -> this.joueCase(lg, col));
        label.setMaxSize(1000,1000);
        label.setAlignment(Pos.CENTER);
        label.setFont(Font.font(24));
      }
    joueur.textProperty().bind(modele.texteJoueur);
  }

  public void joueCase(int lg, int col) {
    if (modele.estFinie()) return;
    try {
      modele.joueCase(lg, col);
    } catch (IllegalStateException ex) {
      new Alert(Alert.AlertType.ERROR,ex.getMessage()).showAndWait();
      return;
    }
    if (modele.estGagne(modele.JOUEUR_X))
      onGagne(modele.JOUEUR_X);
    else if (modele.estGagne(modele.JOUEUR_O))
      onGagne(modele.JOUEUR_O);
    else if (modele.estFinie())
      onGagne(null);
  }

  private void onGagne(String joueur) {
	String result = null;
    if (joueur != null) {
    	TextInputDialog dialogue = new TextInputDialog();
    	dialogue.setTitle("Gagnant");
    	dialogue.setHeaderText("Donnez le nom du gagnant :");
    	dialogue.setContentText("Nom du joueur :");
    	dialogue.showAndWait();
    	result = dialogue.getResult();
    	this.table.ajouteVictoire(result);
    }
    else {
    	this.table.ajouteNulle();
    }
    try {
		onMenuTable(null);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    
    
  }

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
}
