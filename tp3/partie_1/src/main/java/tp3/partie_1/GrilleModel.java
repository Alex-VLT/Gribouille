package tp3.partie_1;

import javafx.beans.property.SimpleStringProperty;

public class GrilleModel {
	SimpleStringProperty[][] tabString = new SimpleStringProperty[3][3];
	
	public GrilleModel() {
		for (int i = 0;i < 3;i++) {
			for (int j=0;j<3;j++) {
				tabString[i][j] = new SimpleStringProperty("Beluga");
			}
		}
	}
	
	public SimpleStringProperty getCase(int lg, int col) {
		return tabString[lg][col];
	}
	
	public void setCase(int lg, int col,String text) {
		tabString[lg][col].set(text);
	}
}
