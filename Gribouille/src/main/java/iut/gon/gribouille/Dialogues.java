package iut.gon.gribouille;

import java.util.Optional;

import iut.gon.gribouille.controller.Controller;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

public class Dialogues {
	
	public static boolean confirmation() {
		TextInputDialog boite_dialogue = new TextInputDialog();
		boite_dialogue.setTitle("Confirmation de la fermeture de la fenêtre");
		boite_dialogue.setContentText("Quittez l'application ? Tapez \"oui\" pour confirmer la fermeture");
		Optional<String> choix = boite_dialogue.showAndWait();
		if (choix.isEmpty()){
			return false;
		}
		if (choix.get().equalsIgnoreCase("oui")) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static boolean confirmationSauvegarder(Controller controller) {
		ButtonType oui = new ButtonType("Quitter sans sauvegarder");
		ButtonType non = new ButtonType("Quitter et sauvegarder");
		ButtonType pasQuitter = new ButtonType("Ne pas Quitter");
		Alert alerte = new Alert(AlertType.CONFIRMATION);
		alerte.setTitle("Confirmation de Sauvegarde");
		alerte.setHeaderText("Voulez-vous sauvegardez ?");
		alerte.setContentText("Cette action est irréversible.");
		alerte.getButtonTypes().clear();
		alerte.getButtonTypes().setAll(oui,non,pasQuitter);
		Optional<ButtonType> result = alerte.showAndWait();
		if (result == null) {
			return false;
		}
		else if (result.get() == oui) {
			Platform.exit();
			return true;
		}
		else if (result.get() == non) {
			controller.menusPartieController.sauvegarder();
			Platform.exit();
			return true;
		}
		return false;
	}
}
