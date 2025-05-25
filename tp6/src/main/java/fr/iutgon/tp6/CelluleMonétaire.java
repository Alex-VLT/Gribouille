package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.Ligne;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.paint.Color;

public class CelluleMonétaire extends TableCell<Ligne,Number> {
	public CelluleMonétaire() {
		setAlignment(Pos.CENTER_RIGHT);
	}
	
	@Override
	public void updateItem(Number objet, boolean empty) {
		super.updateItem(objet, empty);
		if (empty || objet == null ) {
			setGraphic(null);
			setText(null);
		}
		else {
			setText(String.format("%.2f €",objet.floatValue()));
			if (objet.floatValue() < 0) {
				setTextFill(Color.RED);
			}		
		}
	}
}
