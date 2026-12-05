
import java.sql.SQLException
;


import java.sql.DriverManager;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import com.mysql.jdbc.*;
import com.mysql.jdbc.Statement;


public class connexion {
	
	private Connection connection;

	public void loadDriver(){
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e1) {
			 System.err.println("Driver mysql not Found");
		}
	}
	
	public void connect(){
		String url = "jdbc:mysql://localhost/entreprise";
		try {
		     connection = (Connection) DriverManager.getConnection(url, "root", "");
		     System.err.println("connection OK");
		}
		catch (SQLException e) {
		      System.err.println("Error opening SQL connection: " + e.getMessage());
		}
	}
	
	public void disconnect(){
		try {
			connection.close();
			}
			catch (SQLException e) {
			       System.err.println("Error closing connection:" + e.getMessage());
			}
	}
	
	public void select(){
		String query = "SELECT nom FROM personne;";
		try {
			Statement statement = (Statement) connection.createStatement();
			ResultSet resultSet = (ResultSet) statement.executeQuery(query);
		}
		catch (SQLException e) {
		      System.err.println("Error executing query: " + e.getMessage());
		}
	}
	
	public void update(){
	   String query = "UPDATE personne SET prenom='mohamed youssef' WHERE prenom='youssef11';";
				try {
					Statement statement = (Statement) connection.createStatement();
					int result = statement.executeUpdate(query);
					System.err.println(result);
					statement.close();
				}
				catch (SQLException e) {
				System.err.println("Error executing query: " + e.getMessage());
				}
	}
	
	public void selectWithPreparedStatement(){
		PreparedStatement pSmt;
		try {
			pSmt = (PreparedStatement) connection.prepareStatement("SELECT * FROM personne WHERE id > ? AND ville = ?" );
			pSmt.setInt(1, 22);
			pSmt.setString(2, "Tunis"); 
			ResultSet rs = (ResultSet) pSmt.executeQuery();
			 //Lecture des données à partir d'un resultSet
			while (rs.next()) {
				System.out.println(rs.getString("nom")+ " – " + rs.getInt("id"));
			}
			//Clôturer statement
			pSmt.close();
		} catch (SQLException e) {
			System.err.println("Error executing query: " + e.getMessage());
		}

	}
	
	public void ajouterPersonne(Integer id, String nom, String prenom, String ville){
		String query = "insert into personne (id, nom, prenom, ville) values (\""+ id+ "\",\"" + nom +"\",\""+ prenom +"\",\""+ville+"\");";
		try {
			Statement statement = (Statement) connection.createStatement();
			int result = statement.executeUpdate(query);
			System.err.println(result);
			statement.close();
		}
		catch (SQLException e) {
		System.err.println("Error executing query: " + e.getMessage());
		}
	}
	
/*	

*/	
	public static void main(String args[]){
		connexion con = new connexion();
		con.loadDriver();
		con.connect();
		con.update();
		con.select();
		con.selectWithPreparedStatement();
		con.disconnect();
	}
}