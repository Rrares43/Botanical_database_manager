package plantation;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.sql.ResultSet;

public class addplantcharController {
	@FXML private ComboBox<Plants> cb_plant;
	@FXML private ComboBox<Characteristics> cb_char;
	@FXML private TextField txt_pc_value;
	
	private DBOperations db = new DBOperations();
	
	@FXML
	public void initialize() {
		loadComboBoxData();
	}
	
	private void loadComboBoxData() {
		try {
			db.connect();
			
			ObservableList<Plants> plantList = FXCollections.observableArrayList();
			ResultSet rsP = db.vedeTabel("plants");
			while(rsP.next()) {
				plantList.add(new Plants(rsP.getInt("plant_id"), rsP.getString("scientific_name"), rsP.getString("common_name"), rsP.getString("family")));
			}
			cb_plant.setItems(plantList);
			
			ObservableList<Characteristics> charList = FXCollections.observableArrayList();
            ResultSet rsC = db.vedeTabel("characteristics");
            while (rsC.next()) {
                charList.add(new Characteristics(rsC.getInt("char_id"), rsC.getString("trait"), rsC.getString("description")));
            }
            cb_char.setItems(charList);
            db.disconnect();
            
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@FXML
	private void handleSave(ActionEvent event) {
		Plants selectedPlant = cb_plant.getSelectionModel().getSelectedItem();
		Characteristics selectedChar = cb_char.getSelectionModel().getSelectedItem();
		String val = txt_pc_value.getText();
		
		if(selectedPlant != null && selectedChar != null && !val.isEmpty()) {
			try {
				db.connect();
				db.adaugaLegatura(selectedPlant.getPlant_id(), selectedChar.getChar_id(), val);
				db.disconnect();
				closeWindow();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
	}
	
	@FXML private void handleCancel(ActionEvent event) { closeWindow(); }
	
	private void closeWindow() {
		Stage stage = (Stage) txt_pc_value.getScene().getWindow();
		stage.close();
	}
	
}





