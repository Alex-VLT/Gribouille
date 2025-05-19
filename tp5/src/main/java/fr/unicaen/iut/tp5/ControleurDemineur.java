package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.TextAlignment;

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
	
	private static  Background inconnu = new Background (new BackgroundFill(Color.AQUA,CornerRadii.EMPTY,Insets.EMPTY));
	private static  Background libre = new Background (new BackgroundFill(Color.LIGHTGRAY,CornerRadii.EMPTY,Insets.EMPTY));
	private static  Background echec = new Background (new BackgroundFill(Color.RED,CornerRadii.EMPTY,Insets.EMPTY));
	private static  Background marquée = new Background (new BackgroundFill(Color.LEMONCHIFFON,CornerRadii.EMPTY,Insets.EMPTY));
	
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
		for (int ligne = 0; ligne < Integer.valueOf(userdata[1]);ligne++) {
			for (int colonne = 0; colonne < Integer.valueOf(userdata[0]);colonne++) {
				Label l =  new Label();
				l.setBackground(inconnu);
				l.setText(model.getText(ligne, colonne));
				l.setTextAlignment(TextAlignment.CENTER);
				l.setPrefSize(31, 31);
				int ligne2 = ligne;
				int colonne2 = colonne;
				l.addEventHandler(MouseEvent.MOUSE_CLICKED,new EventHandler<MouseEvent>() {
					@Override
					public void handle(MouseEvent event) {
						if (model.estPerdu()) {
							event.consume();
						}
						MouseButton button = event.getButton();
						if (event.isConsumed()) {
							
						}
						else {
							if (button == MouseButton.PRIMARY) {
								if (l.getBackground() == libre);
								else {
									model.revele(ligne2, colonne2);
									if(model.estPerdu()) {
										l.setBackground(echec);
										
									}
									else {
										l.setBackground(libre);
									}
									l.setText(model.getText(ligne2, colonne2));
								}
							}
							else if (button == MouseButton.SECONDARY){
								if (l.getBackground() == libre || l.getBackground() == echec);
								else if (l.getBackground() == marquée) {
									model.marque(ligne2, colonne2);
									l.setBackground(inconnu);
									l.setText(model.getText(ligne2, colonne2));
								}
								else {
									model.marque(ligne2, colonne2);
									l.setBackground(marquée);
									l.setText(model.getText(ligne2, colonne2));
								}
								
							}
							
						}
					}
					
				});
				gridPane.add(l, colonne2, ligne2);
			}
		}
	}
}

