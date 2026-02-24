package plantation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class addcharController {
	@FXML private TextField txt_Trait_dialog;
    @FXML private TextField txt_Desc_dialog;

    private DBOperations db = new DBOperations();

    private int currentCharId = 0;
    
    @FXML
    private void handleSave(ActionEvent event) {
        try {
        	String trait = txt_Trait_dialog.getText();
        	String desc = txt_Desc_dialog.getText();
        	
        	if(currentCharId == 0) {
        		db.connect();
            	db.adaugaChar(trait, desc);
            	db.disconnect();
        	}
        	else {
        		db.modificaCaracteristica(currentCharId, trait, desc);
        	}
            closeWindow(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void setCharacteristicData(int id, String trait, String description) {
    	this.currentCharId = id;
    	txt_Trait_dialog.setText(trait);
    	txt_Desc_dialog.setText(description);
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        closeWindow(event);
    }

    private void closeWindow(ActionEvent event) {
        Stage stage = (Stage) txt_Trait_dialog.getScene().getWindow();
        stage.close();
    }
}
