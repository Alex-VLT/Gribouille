package iut.gon.tp2;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class TP2App extends Application {

  private BorderPane contenu;
  private ListView<String> gauche;
  private ListView<String> droite;
  private Button versGauche;
  private Button versDroite;
  private Button retireTout;
  private Button ajouteTout;

  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(TP2App.class.getResource("Tp2.fxml"));
    contenu = fxmlLoader.load();
    Scene scene = new Scene(contenu);
    extraitIds(scene);

    prepareMenus((MenuBar) scene.lookup("#menus"));
    prepareListe();
    prepareBoutons();
    prepareFermeture(stage);

    stage.setTitle("Gestion de groupe");
    stage.setScene(scene);
    stage.show();
  }

  /** Prépare la fenêtre pour demander confirmation avant fermeture */
  private void prepareFermeture(Stage stage) {
    stage.setOnCloseRequest(event -> {
      Alert confirmer = new Alert(Alert.AlertType.CONFIRMATION,"Voulez vous quitter l'application",ButtonType.YES,ButtonType.NO);
      ButtonType bouton = confirmer.showAndWait().get();
      if (bouton != ButtonType.YES) {
    	  event.consume();
      }
    });
  }

  /** Prépare les actions des boutons */
  private void prepareBoutons() {
    ajouteTout.setOnAction(this::onAjouteTout);
    retireTout.setOnAction(this::onRetireTout);
    versDroite.addEventHandler(ActionEvent.ACTION, event -> {
    	int index = gauche.getSelectionModel().getSelectedIndex();
    	if (index != -1) {
    		droite.getItems().add(gauche.getItems().get(index));
    		gauche.getItems().remove(index);
    		gauche.getSelectionModel().clearSelection();
    	}
    });
    
    versGauche.addEventHandler(ActionEvent.ACTION, event -> {
    	int index = droite.getSelectionModel().getSelectedIndex();
    	if (index != -1) {
    		gauche.getItems().add(droite.getItems().get(index));
    		droite.getItems().remove(index);
    		droite.getSelectionModel().clearSelection();
    	}
    });
  }

  /** Ajoute tous les éléments de gauche dans la liste de droite
   Active le bouton "Retirer tout" et désactive le bouton "Ajouter tout" */
  private void onAjouteTout(ActionEvent actionEvent) {
    droite.getItems().addAll(gauche.getItems());
    gauche.getItems().clear();
    retireTout.setDisable(false);
	ajouteTout.setDisable(true);
  }

  /** Ajoute tous les éléments de droite dans la liste de gauche
   Active le bouton "Ajouter tout" et désactive le bouton "Retirer tout" */
  private void onRetireTout(ActionEvent actionEvent) {
	  gauche.getItems().addAll(droite.getItems());
	  droite.getItems().clear();
	  retireTout.setDisable(true);
	  ajouteTout.setDisable(false);

  }

  /** Prépare les menus et leurs événements */
  private void prepareMenus(MenuBar menus) {
    Menu _Fichiers = new Menu("_Fichiers");
    Menu _Aide = new Menu("_Aide");
    MenuItem quitter = new MenuItem("Quitter");
    MenuItem aPropos = new MenuItem("À propos");
    _Fichiers.getItems().addAll(quitter);
    _Aide.getItems().addAll(aPropos);
    menus.getMenus().addAll(_Fichiers,_Aide);
    quitter.addEventHandler(ActionEvent.ACTION,event-> Platform.exit() );
    aPropos.addEventHandler(ActionEvent.ACTION, event-> {
    	Alert alerte = new Alert(Alert.AlertType.NONE,"Fait par...vous!",ButtonType.CLOSE);
    	alerte.setTitle("Par qui c'est fait si t'as oublié");
    	alerte.show();
    	}
    );
  }

  /**
   Remplit la liste de gauche avec des valeurs
   Active le bouton "Ajouter tout"
   */
  private void prepareListe() {
    String message = new String("Bonsoir je suis à gauche");
    String message2 = new String ("Bonjour je suis le message numéro 2 et je suis toujours à gauche");
    gauche.getItems().addAll(message,message2);
    ajouteTout.setDisable(false);
  }

  private void extraitIds(Scene scene) {
    gauche = (ListView<String>) scene.lookup("#gauche");
    droite = (ListView<String>) scene.lookup("#droite");
    versGauche = (Button) scene.lookup("#versGauche");
    versDroite = (Button) scene.lookup("#versDroite");
    retireTout = (Button) scene.lookup("#retireTout");
    ajouteTout = (Button) scene.lookup("#ajouteTout");
  }

  public static void main(String[] args) {
    launch();
  }
}
