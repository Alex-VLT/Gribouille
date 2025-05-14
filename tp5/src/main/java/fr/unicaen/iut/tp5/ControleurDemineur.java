package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class ControleurDemineur implements Initializable{
	private ModeleDemineur model;
	
	@FXML
	private ToggleGroup difficulté;
	
	@FXML 
	private RadioMenuItem facile;
	
	@FXML
	private RadioMenuItem moyen;
	
	@FXML
	private RadioMenuItem difficile;
	
	@FXML
	private Label label1;
	
	@FXML
	private Label label2;
	
	@FXML
	private TextField nbInconnus;
	
	@FXML 
	private TextField nbMarques;
	
	@FXML
	private GridPane gridPane;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		this.model = new ModeleDemineur (0,0,0);
		this.nbInconnus.setText(String.valueOf(model.getNbInconnues()));
		this.nbMarques.setText(String.valueOf(model.getNbMarques()));
		this.difficulté.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {

			@Override
			public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
				if(difficulté.getSelectedToggle() != null) {
					initGrille(String.valueOf(difficulté.getSelectedToggle().getUserData()));
				}
			}
			
		});
	}
	
	public void initGrille(String data) {
		String[] userdata = data.split(";");
		gridPane.getRowConstraints().clear();
		gridPane.getColumnConstraints().clear();
		this.model = new ModeleDemineur(Integer.valueOf(userdata[1]),Integer.valueOf(userdata[0]),Integer.valueOf(userdata[2]));
		for (int i = 0; i < Integer.valueOf(userdata[1]);i++) {
			gridPane.getRowConstraints().add(new RowConstraints(32));
		}
		for (int i = 0; i < Integer.valueOf(userdata[0]);i++) {
			gridPane.getColumnConstraints().add(new ColumnConstraints(32));
		}
		this.nbInconnus.setText(String.valueOf(model.getNbInconnues()));
		this.nbMarques.setText(String.valueOf(model.getNbMarques()));
	}

}
