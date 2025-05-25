package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.FloatBinding;
import javafx.beans.binding.NumberExpression;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class FactureController implements Initializable {
  public TableView<Ligne> table;
  public TableColumn<Ligne, Integer> qte;
  public TableColumn<Ligne, Produit> produit;
  public TableColumn<Ligne, Number> prixUnitaire;
  public TableColumn<Ligne, Number> totalHT;
  public TableColumn<Ligne, Number> totalTTC;
  public TextField sommeFacture;

  /**
   Called to initialize a controller after its root element has been completely processed.

   @param location  The location used to resolve relative paths for the root object, or
   {@code null} if the location is not known.
   @param resources The resources used to localize the root object, or {@code null} if
   */
  @Override
  public void initialize(URL location, ResourceBundle resources) {
    qte.setCellValueFactory(new PropertyValueFactory<>("qte"));
    // j'ai cherché sur internet un exemple pour un objet comme un produit 
    // Et pas un entier car faire comme la ligne d'avant faisait afficher toutes les propriétés de produit
    // j'avais pas vu que sur le sujet ça expliquait
    produit.setCellValueFactory(colonne -> colonne.getValue().produitProperty());
    Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>> callback2 = new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number> >(){

        @Override
        public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
            return Bindings.select(param.getValue().produitProperty(), "prix");
        }
    }; // j'ai été aidé pour cette partie par un ami qui a été aidé par Jacquier pour cette partie
    // car dcp j'avais pas du tout fait ça mais cela ne marchait pas lors du changement de produit
    prixUnitaire.setCellValueFactory(callback2);    
    totalHT.setCellValueFactory(colonne -> colonne.getValue().totalHTProperty());
    totalTTC.setCellValueFactory(colonne -> colonne.getValue().totalTTCProperty());
    qte.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
    StringConverter<Produit> conversion = new StringConverter<Produit>() {
    	@Override
    	public String toString(Produit produit) {
    		return produit.getNom();
    	}
    	
    	@Override
    	public Produit fromString(String nomProduit) {
    		for (int i = 0; i < FabriqueProduits.getProduits().size();i++) {
    			if(FabriqueProduits.getProduits().get(i).getNom() == nomProduit) {
    				return FabriqueProduits.getProduits().get(i);
    			}
    		}
    		return null;
    	}
    };
    // Comme ça veut pas marcher avec cette ligne : 
    // produit.setCellFactory(ChoiceBoxTableCell.forTableColumn(conversion,FabriqueProduits.getProduits()));
    // faut convertir la list en Observable List du coup je fais une ligne en plus 
    ObservableList<Produit> liste = FXCollections.observableArrayList(FabriqueProduits.getProduits()); // Merci pour l'aide sur le sujet
    produit.setCellFactory(ChoiceBoxTableCell.forTableColumn(conversion,liste));
    // Resultat cela marche mais mon prix unitaire ne change pas donc je vais le modifier 
    totalHT.setCellFactory(colonne -> new CelluleMonétaire()); 
    totalTTC.setCellFactory(colonne -> new CelluleMonétaire());  
    }

  public void onAjouter(ActionEvent actionEvent) {
	  Random random = new Random();
	  Ligne ligne = new Ligne(random.nextInt(15) + 1,FabriqueProduits.getProduits().get(2));
	  this.table.getItems().add(ligne);
	  NumberExpression  total = this.table.getItems().get(0).totalTTCProperty();
	  for (int i = 1;i < this.table.getItems().size();i++) {
		  total = Bindings.add(total,this.table.getItems().get(i).totalTTCProperty());
	  }
	  sommeFacture.textProperty().bind(Bindings.format("%.2f €", total));
  }
}
