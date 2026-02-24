package plantation;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Plant_Characteristics {
	private final IntegerProperty plant_id;
	private final IntegerProperty char_id;
	private final StringProperty value;
	
	public Plant_Characteristics(Integer plant_id, Integer char_id, String value) {
		this.plant_id = new SimpleIntegerProperty(plant_id);
		this.char_id = new SimpleIntegerProperty(char_id);
		this.value = new SimpleStringProperty(value);
	}
	
	public Integer getPlant_id() {
		return plant_id.get();
	}
	
	public Integer getChar_id() {
        return char_id.get();
    }

    public String getValue() {
        return value.get();
    }
    
    public void setPlant_id(Integer valoare) {
    	plant_id.set(valoare);
    }
    
    public void setChar_id(Integer valoare) {
        char_id.set(valoare);
    }

    public void setValue(String valoare) {
        value.set(valoare);
    }
    
    public IntegerProperty plant_idProperty() {
    	return plant_id;
    }
    
    public IntegerProperty char_idProperty(){
    	return char_id;
    }
    
    public StringProperty valueProperty() {
    	return value;
    }
}
