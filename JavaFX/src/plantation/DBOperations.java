package plantation;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet; 
import java.sql.SQLException; 
import java.sql.Statement; 

public class DBOperations {
	String error; 
	Connection con; 
	
	public DBOperations() { 
	} 
	public Connection connect() throws ClassNotFoundException, SQLException, Exception { 
	try { 
		Class.forName("com.mysql.cj.jdbc.Driver"); 
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/plantation?useSSL=false", "root", "12345rosdfmslp");
	} catch (ClassNotFoundException cnfe) { 
		error = "ClassNotFoundException: Nu s-a gasit driverul bazei de date."; 
		throw new ClassNotFoundException(error); 
	} catch (SQLException cnfe) { 
		error = "SQLException: Nu se poate conecta la baza de date."; 
		throw new SQLException(error); 
	} catch (Exception e) { 
		error = "Exception: A aparut o exceptie neprevazuta in timp ce se stabilea legatura la baza de date."; 
		throw new Exception(error); 
	}
		return con;
	} 
	
	    public ResultSet vedeTabel(String tabel) throws SQLException, Exception { 
	        ResultSet rs = null; 
	        try { 
	            String queryString = ("select * from `plantation`.`" + tabel + "`;"); 
	            Statement stmt = con.createStatement(); 
	            rs = stmt.executeQuery(queryString); 
	        } catch (SQLException sqle) { 
	            error = "SQLException: Interogarea nu a fost posibila."; 
	            throw new SQLException(error); 
	        } catch (Exception e) { 
	            error = "A aparut o exceptie in timp ce se extrageau datele."; 
	            throw new Exception(error); 
	        } 
	        return rs; 
	    } 
	    
	    
	    public ResultSet vedePlantChars() throws SQLException{
	    	String query = "select p.scientfic_name, c.trait, pc.value" +
	    					"from plant_characteristics pc"+
	    					"join plants p on pc.plant_id = p.plant_id"+
	    					"join characteristics c on pc.char_id = c.char_id";
	    	Statement stmt = con.createStatement();
	    	return stmt.executeQuery(query);
	    }
	    
	    
	    public void disconnect() throws SQLException { 
	        try { 
	            if (con != null) { 
	                con.close(); 
	            } 
	        } catch (SQLException sqle) { 
	            error = ("SQLException: Nu se poate inchide conexiunea la baza de date."); 
	            throw new SQLException(error); 
	        } 
	    } 
	 
	    public void adaugaPlanta(String Science_Name, String Common_Name, String Family) throws SQLException { 
	        try { 
	             
	            Statement stmt; 
	            stmt = con.createStatement(); 
	            stmt.executeUpdate("insert into `plantation`.`plants`(scientific_name, common_name, family) values('" + Science_Name + "', '" + Common_Name + "', '" + Family + "');"); 
	        } catch (SQLException sqle) { 
	            error = "ExceptieSQL: Reactualizare nereusita; este posibil sa existe duplicate."; 
	            throw new SQLException(error); 
	        } 
	    } 
	   
	     
	    public void adaugaChar(String Trait, String Desc) throws SQLException { 
	        try { 
	            
	            Statement stmt; 
	            stmt = con.createStatement(); 
	            stmt.executeUpdate("insert into `plantation`.`characteristics`(trait, description) values('" + Trait + "', '" + Desc + "');");
	        } catch (SQLException sqle) { 
	            error = "ExceptieSQL: Reactualizare nereusita; este posibil sa existe duplicate."; 
	            throw new SQLException(error); 
	        } 
	    } 
	    
	    public void adaugaLegatura(int plantId, int charId, String value) throws SQLException {
	    	String query = "INSERT INTO plant_characteristics (plant_id, char_id, value) VALUES (?, ?, ?)";
	        
	        try (java.sql.PreparedStatement pstmt = con.prepareStatement(query)) {
	            pstmt.setInt(1, plantId);   
	            pstmt.setInt(2, charId);     
	            pstmt.setString(3, value);  
	            
	            pstmt.executeUpdate();
	        } catch (SQLException sqle) {
	            
	            System.err.println("SQL State: " + sqle.getSQLState());
	            System.err.println("Error Code: " + sqle.getErrorCode());
	            System.err.println("Message: " + sqle.getMessage());
	            throw new SQLException("Exceptie: Adaugare legatura nereusita. " + sqle.getMessage());
	        }
	    }
	    
	    public void stergeTabela(String tabela, String denumirePK, long id) throws SQLException, Exception { 
	        if (con != null) { 
	            try { 
	                 
	                Statement stmt; 
	                stmt = con.createStatement(); 
	                stmt.executeUpdate("delete from " + tabela + " where " + denumirePK + " = '" + id + "';"); 
	            } catch (SQLException sqle) { 
	                error = "ExceptieSQL: Stergere nereusita; este posibil sa existe duplicate."; 
	                throw new SQLException(error); 
	            } 
	        } else { 
	            error = "Exceptie: Conexiunea cu baza de date a fost pierduta."; 
	            throw new Exception(error); 
	        } 
	    } 
	 
	    public void modificaTabela(String tabela, String primarykey, long ID, String[] campuri, String[] valori) 
	            throws SQLException, Exception { 
	        String update = "update " + tabela + " set "; 
	        String temp = ""; 
	        if (con != null) { 
	            try { 
	                for (int i = 0; i < campuri.length; i++) { 
	                    if (i != (campuri.length - 1)) { 
	                        temp = temp + campuri[i] + "='" + valori[i] + "', "; 
	                    } else { 
	                        temp = temp + campuri[i] + "='" + valori[i] + "' where " + primarykey + " = '" + ID + "';"; 
	                    } 
	                } 
	                update = update + temp; 
	               
	                Statement stmt; 
					stmt = con.createStatement(); 
					stmt.executeUpdate(update); 
					} 
	            	catch (SQLException sqle) { 
						error = "ExceptieSQL: Reactualizare nereusita; este posibil sa existe duplicate."; 
						throw new SQLException(error); 
					} 
					} 
	        	else { 
					error = "Exceptie: Conexiunea cu baza de date a fost pierduta."; 
					throw new Exception(error); 
					} 
				} 
	    
	public void afisare(ResultSet rs) throws ClassNotFoundException, SQLException, Exception{ 
			int Plant_id; 
			String Science_Name, Common_Name, Family; 
			while(rs.next()){ 
				Plant_id = rs.getInt("Plant_id"); 
				Science_Name = rs.getString("Science_Name"); 
				Common_Name = rs.getString("Common_Name"); 
				Family = rs.getString("Family"); 
				System.out.println("Plant_id = " + Plant_id + ", Science_Name = " + Science_Name + ", Common_Name = " + Common_Name + ", Family = " + Family); 
			} 
	}
	
	public void modificaPlanta(int id, String scientificName, String commonName, String family) {
		String sql = "UPDATE plants SET scientific_name = ?, common_name = ?, family = ? WHERE plant_id = ?";
		
		try (Connection conn = this.connect();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setString(1, scientificName);
			pstmt.setString(2, commonName);
	        pstmt.setString(3, family);
	        pstmt.setInt(4, id);
	        
	        pstmt.executeUpdate();
	        
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}	
	}
	
	public void modificaCaracteristica(int id, String trait, String description) {
		String sql = "UPDATE characteristics SET trait = ?, description = ? WHERE char_id = ?";
		
		try (Connection conn = this.connect();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
				
				pstmt.setString(1, trait);
				pstmt.setString(2, description);
				pstmt.setInt(3, id);
				
				pstmt.executeUpdate();
				
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void modificaLegatura(int oldplantId, int oldcharId, int newplantId, int newcharId, String newValue) {
		String sql = "UPDATE plant_characteristics SET plant_id = ?, char_id = ?, value = ? WHERE plant_id = ? AND char_id = ?";
		
		try (Connection conn = this.connect();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
				
				pstmt.setInt(1, newplantId);
				pstmt.setInt(2, newcharId);
				pstmt.setString(3, newValue);
				
				pstmt.setInt(4, oldplantId);
				pstmt.setInt(5, oldcharId);
				
				pstmt.executeUpdate();
				
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	
	
}
