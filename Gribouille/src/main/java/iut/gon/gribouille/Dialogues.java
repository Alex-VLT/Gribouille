package iut.gon.gribouille;

import java.util.Optional;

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
}
