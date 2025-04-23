package tp3.partie_1;

public class GrilleModel {
	String[][] tabString = new String[3][3];
	
	public GrilleModel() {
		for (int i = 0;i < 3;i++) {
			for (int j=0;j<3;j++) {
				tabString[i][j] = ("Beluga");
			}
		}
	}
	
	public String getCase(int lg, int col) {
		return tabString[lg][col];
	}
	
	public void setCase(int lg, int col,String text) {
		tabString[lg][col] = text;
	}
}
