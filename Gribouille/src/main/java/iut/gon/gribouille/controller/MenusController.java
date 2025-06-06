package iut.gon.gribouille.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.Initializable;

public class MenusController implements Initializable{
	private GribouilleController controller;
	
	public void setController(GribouilleController controller) {
		this.controller = controller;
	}
	
	public void onQuitter() {
		if (controller.onQuitter()) {
			Platform.exit();
		};
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		
	}

}
