package plantation;

import java.net.URL;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import java.io.IOException;


public class plantController implements Initializable {


    @FXML private TableView<Plants> tabela_plants;
    @FXML private TableColumn<Plants, Integer> atribut_idplant;
    @FXML private TableColumn<Plants, String> atribut_NameS;
    @FXML private TableColumn<Plants, String> atribut_NameC;
    @FXML private TableColumn<Plants, String> atribut_FamilyP;


    @FXML private TableView<Characteristics> tabela_characteristics;
    @FXML private TableColumn<Characteristics, Integer> col_charId;
    @FXML private TableColumn<Characteristics, String> col_trait;
    @FXML private TableColumn<Characteristics, String> col_desc;

    @FXML private TableView<Plant_Characteristics> tabela_PlantChars;
    @FXML private TableColumn<Plant_Characteristics, Integer> col_pc_plantId;
    @FXML private TableColumn<Plant_Characteristics, Integer> col_pc_charId;
    @FXML private TableColumn<Plant_Characteristics, String> col_pc_value;
    
    
    private DBOperations jb;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        jb = new DBOperations();
    }

    @FXML
    private void IncarcaPlante(ActionEvent event) {
        try {
            jb.connect();
            ObservableList<Plants> datePlante = FXCollections.observableArrayList();
            ResultSet rs = jb.vedeTabel("plants");

            while (rs.next()) {
                datePlante.add(new Plants(
                    rs.getInt("plant_id"),
                    rs.getString("scientific_name"),
                    rs.getString("common_name"),
                    rs.getString("family")
                ));
            }


            atribut_idplant.setCellValueFactory(new PropertyValueFactory<>("Plant_id"));
            atribut_NameS.setCellValueFactory(new PropertyValueFactory<>("Scientific_Name"));
            atribut_NameC.setCellValueFactory(new PropertyValueFactory<>("Common_Name"));
            atribut_FamilyP.setCellValueFactory(new PropertyValueFactory<>("Family"));

            tabela_plants.setItems(datePlante);
            jb.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void IncarcaCaracteristici(ActionEvent event) {
        try {
            jb.connect();
            ObservableList<Characteristics> dateChars = FXCollections.observableArrayList();
            ResultSet rs = jb.vedeTabel("characteristics");

            while (rs.next()) {
                dateChars.add(new Characteristics(
                    rs.getInt("char_id"),
                    rs.getString("trait"),
                    rs.getString("description")
                ));
            }


            col_charId.setCellValueFactory(new PropertyValueFactory<>("char_id"));
            col_trait.setCellValueFactory(new PropertyValueFactory<>("Trait"));
            col_desc.setCellValueFactory(new PropertyValueFactory<>("Description"));

            tabela_characteristics.setItems(dateChars);
            jb.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void IncarcaPlantCharacteristics(ActionEvent event){
    	try {
    		jb.connect();
    		ObservableList<Plant_Characteristics> dataPlantChars = FXCollections.observableArrayList();
    		ResultSet rs = jb.vedeTabel("plant_characteristics");
    		
    		while(rs.next()) {
    			dataPlantChars.add(new Plant_Characteristics(
    				rs.getInt("plant_id"),
    				rs.getInt("char_id"),
    				rs.getString("value")
    			));
    		}
    		
    		col_pc_plantId.setCellValueFactory(new PropertyValueFactory<>("plant_id"));
    		col_pc_charId.setCellValueFactory(new PropertyValueFactory<>("char_id"));
            col_pc_value.setCellValueFactory(new PropertyValueFactory<>("value"));
            
            tabela_PlantChars.setItems(dataPlantChars);
            jb.disconnect();
    		
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
    }
    
    @FXML private TextField txt_Sname, txt_Cname, txt_Family;
    
    @FXML
    private void adaugaPlantaNoua(ActionEvent event) {
    	try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdaugarePlanta.fxml"));
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            String css = this.getClass().getResource("application.css").toExternalForm();
            scene.getStylesheets().add(css);
            
            Stage stage = new Stage();
            stage.setTitle("Add New Plant");
            
            stage.initModality(Modality.APPLICATION_MODAL); 
            stage.setScene(scene);
            stage.showAndWait();
          
            IncarcaPlante(null);            
        } catch (IOException e) {
            System.err.println("Could not load the Dialog FXML: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    private void modificaPlantaSelectata(ActionEvent event) {
        
        Plants selectedPlant = tabela_plants.getSelectionModel().getSelectedItem();
        
        if (selectedPlant == null) {
            System.out.println("Please select a plant first!");
            return; 
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdaugarePlanta.fxml"));
            Parent root = loader.load();
            
            addplantController dialogController = loader.getController();
            
            dialogController.setPlantData(
                selectedPlant.getPlant_id(), 
                selectedPlant.getScientific_Name(), 
                selectedPlant.getCommon_Name(), 
                selectedPlant.getFamily()
            );

            Stage stage = new Stage();
            stage.setTitle("Modify Plant");
            stage.initModality(Modality.APPLICATION_MODAL);
            
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
            stage.setScene(scene);
            stage.showAndWait();
            
            IncarcaPlante(null);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML private TextField txt_Trait, txt_Description;

    @FXML
    private void adaugaCaracteristicaNoua(ActionEvent event) {
        try {
        	FXMLLoader loader = new FXMLLoader(getClass().getResource("AdaugareCaracteristica.fxml"));
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            String css = this.getClass().getResource("application.css").toExternalForm();
            scene.getStylesheets().add(css);
            
            Stage stage = new Stage();
            stage.setTitle("Add New Characteristic");
            
            stage.initModality(Modality.APPLICATION_MODAL); 
            stage.setScene(scene);
            stage.showAndWait();
           
            IncarcaPlante(null); 
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    @FXML
    private void modificaCaracteristicaSelectata(ActionEvent event) {
        Characteristics selectedChar = tabela_characteristics.getSelectionModel().getSelectedItem();

        if (selectedChar == null) {
            System.out.println("Please select a characteristic first!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdaugareCaracteristica.fxml")); 
            Parent root = loader.load();

            addcharController dialogController = loader.getController();

            
            dialogController.setCharacteristicData(
                selectedChar.getChar_id(), 
                selectedChar.getTrait(), 
                selectedChar.getDescription()
            );

           
            Stage stage = new Stage();
            stage.setTitle("Modify Characteristic");
            stage.initModality(Modality.APPLICATION_MODAL);
            
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
            stage.setScene(scene);
            
            stage.showAndWait();

            IncarcaCaracteristici(null); 

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML private TextField txt_pc_PlantID, txt_pc_CharID, txt_pc_Value;
    
    @FXML
    private void adaugaLegaturaNoua(ActionEvent event) {
    	try {
    		FXMLLoader loader = new FXMLLoader(getClass().getResource("AdaugarePlantChar.fxml"));
    		Parent root = loader.load();
    		
    		Scene scene = new Scene(root);
            String css = this.getClass().getResource("application.css").toExternalForm();
            scene.getStylesheets().add(css);
            
    		Stage stage = new Stage();
    		stage.setTitle("Link Plant to a Charcteristic");
    		stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
            
            IncarcaPlantCharacteristics(null);
            
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    @FXML
    private void stergePlanta(ActionEvent event) {
    	Plants selected = tabela_plants.getSelectionModel().getSelectedItem();
    	if(selected != null) {
    		try {
    			jb.connect();
    			jb.stergeTabela("plants", "plant_id", selected.getPlant_id());
    			tabela_plants.getItems().remove(selected);
    			jb.disconnect();
    		}catch (Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    
    @FXML
    private void stergeCaracteristica(ActionEvent event) {
        Characteristics selected = tabela_characteristics.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                jb.connect();
                
                jb.stergeTabela("characteristics", "char_id", selected.getChar_id());
                tabela_characteristics.getItems().remove(selected);
                jb.disconnect();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
    
    @FXML
    private void stergeLegaturaPlantChars(ActionEvent event) {
    	Plant_Characteristics selected = tabela_PlantChars.getSelectionModel().getSelectedItem();
    	if(selected != null) {
    		try {
    			jb.connect();
    			
    			String query = "Delete from plant_characteristics where plant_id ="
    						   + selected.getPlant_id() + " AND char_id = " + selected.getChar_id();
    			java.sql.Statement stmt = jb.con.createStatement();
    			stmt.executeUpdate(query);
    			
    			tabela_PlantChars.getItems().remove(selected);
    			jb.disconnect();
    			
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    
    
    
    
}