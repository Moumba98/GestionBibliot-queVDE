package Livre;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConnexionDB {

	
	private static final String url = "jdbc:mysql://localhost:3306/bibliothequedb?useSSL=false&serverTimezone=UTC";
			
			
			//"jdbc:sqlserver://localhost:64541;databaseName=BibliothequeDB;encrypt=true;trustServerCertificate=true";

	
	//private static final String url = "jdbc:sqlserver://localhost:64541;databaseName=BibliothequeDB";
	private static final String user = "root";
	
			//"Moumba";
	private static final String motDePasse = "";
	
	
	public static Connection getConnexion() throws SQLException  {
		
		return DriverManager.getConnection(url,user,motDePasse);
		
	}
	
	
}
