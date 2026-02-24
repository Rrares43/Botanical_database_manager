package plantation;

import javafx.beans.property.IntegerProperty; 
import javafx.beans.property.SimpleIntegerProperty; 
import javafx.beans.property.SimpleStringProperty; 
import javafx.beans.property.StringProperty;

public class Characteristics {
	private final IntegerProperty char_id; 
    private final StringProperty Trait; 
    private final StringProperty Description; 

 
    public Characteristics(Integer char_id, String Trait, String Description) { 
        this.char_id = new SimpleIntegerProperty(char_id);
        this.Trait = new SimpleStringProperty(Trait); 
        this.Description = new SimpleStringProperty(Description); 
    } 
 
    public Integer getChar_id() { 
        return char_id.get(); 
    }
 
    public String getTrait() { 
        return Trait.get(); 
    } 
 
    public String getDescription() { 
        return Description.get(); 
    } 
 
    public void setchar_id(Integer valoare) { 
        char_id.set(valoare); 
    } 
 
    public void setTrait(String valoare) { 
        Trait.set(valoare); 
    } 
 
    public void setDescription(String valoare) { 
        Description.set(valoare); 
    } 
 
 
    public IntegerProperty char_idProperty() { 
        return char_id; 
    } 
 
    public StringProperty TraitProperty() { 
        return Trait; 
    } 
 
    public StringProperty DescriptionProperty() { 
        return Description; 
    } 
 
    @Override
    public String toString() {
        return getTrait();
    }
    
}
