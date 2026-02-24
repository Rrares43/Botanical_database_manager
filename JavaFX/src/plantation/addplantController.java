package plantation;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class addplantController {
    @FXML private TextField txt_Sname_dialog;
    @FXML private TextField txt_Cname_dialog;
    @FXML private TextField txt_Family_dialog;

    private DBOperations db = new DBOperations();
    
    private int currentPlantId = 0;

    @FXML
    private void handleSave(ActionEvent event) {
        try {
        	String scientific = txt_Sname_dialog.getText();
        	String common = txt_Cname_dialog.getText();
        	String family = txt_Family_dialog.getText();
        	
        	if (currentPlantId == 0) {
	            db.connect();
	            db.adaugaPlanta(scientific, common, family);
	            db.disconnect();
        	}
        	else {
        		db.modificaPlanta(currentPlantId, scientific, common, family);
        	}
            closeWindow(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        closeWindow(event);
    }

    private void closeWindow(ActionEvent event) {
        Stage stage = (Stage) txt_Sname_dialog.getScene().getWindow();
        stage.close();
    }
    
    
    public void setPlantData(int id, String scientific, String common, String family) {
    	this.currentPlantId = id;
    	
    	txt_Sname_dialog.setText(scientific);
    	txt_Cname_dialog.setText(common);
        txt_Family_dialog.setText(family);
        
    }
}