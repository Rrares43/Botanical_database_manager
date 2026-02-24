package plantation;

import javafx.beans.property.IntegerProperty; 
import javafx.beans.property.SimpleIntegerProperty; 
import javafx.beans.property.SimpleStringProperty; 
import javafx.beans.property.StringProperty;

public class Plants {
	private final IntegerProperty Plant_id; 
	private final StringProperty Scientific_Name; 
	private final StringProperty Common_Name; 
	private final StringProperty Family; 
	 
	    public Plants(Integer Plant_id, String Scientific_Name, String Common_Name, String Family) { 
	        this.Plant_id = new SimpleIntegerProperty(Plant_id); 
	        this.Scientific_Name = new SimpleStringProperty(Scientific_Name); 
	        this.Common_Name = new SimpleStringProperty(Common_Name); 
	        this.Family = new SimpleStringProperty(Family); 
	    } 
	 
	    public Integer getPlant_id() { 
	        return Plant_id.get(); 
	    } 
	 
	    public String getScientific_Name() { 
	        return Scientific_Name.get(); 
	    } 
	 
	    public String getCommon_Name() { 
	        return Common_Name.get(); 
	    } 
	 
	    public String getFamily() { 
	        return Family.get(); 
	    } 
	 
	    public void setPlant_id(Integer valoare) { 
	        Plant_id.set(valoare); 
	    } 
	 
	    public void setScientific_Name(String valoare) { 
	        Scientific_Name.set(valoare); 
	    } 
	 
	    public void setCommon_Name(String valoare) { 
	        Common_Name.set(valoare); 
	    } 
	 
	    public void setFamily(String valoare) { 
	        Family.set(valoare); 
	    } 
	 
	    public IntegerProperty Plant_idProperty() { 
	        return Plant_id; 
	    } 
	 
	    public StringProperty Scientific_NameProperty() { 
	        return Scientific_Name; 
	    } 
	 
	    public StringProperty Common_NameProperty() { 
	        return Common_Name; 
	    } 
	 
	    public StringProperty FamilyProperty() { 
	        return Family; 
	    } 
	    
	    @Override
	    public String toString() {
	        return getScientific_Name() + " (" + getCommon_Name() + ")";
	    }
}
