package fr.test.tricot.tools;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

import fr.bs.dev.dico.Dico;

public class ConnectionBdd {
	private static Dico dico = null;
	private Connection cnx = null;
	private volatile static ConnectionBdd instance = null;
	private ConnectionBdd() {
		super();
		dico = ReadProperties.readALLItem(Configuration.getInstance().getPropertiesFile());
		try {
			Class.forName((String) dico.get("driver"));
			cnx = DriverManager.getConnection((String)dico.get("url"),
					(String)dico.get("user"),(String)dico.get("motdepasse"));
			
		}catch (ClassNotFoundException e){
			e.printStackTrace(); // si le driver n'existe pas
		}catch (SQLException e){
			e.printStackTrace(); // Problème avec url, user, pwd
		}
	}
	public Connection getCnx() {
		return cnx;
	}
	public synchronized static ConnectionBdd getInstance() {
		if(instance==null) 
			instance = new ConnectionBdd();
		return instance;
	}
	public void close() {
		if(instance!=null)
			try {
				Enumeration <Driver> ldrivers = DriverManager.getDrivers();
				
				while(ldrivers.hasMoreElements()) {
					Driver driver = ldrivers.nextElement();
					DriverManager.deregisterDriver(driver);
				}
				cnx.close();
			}catch (SQLException e) {
				e.printStackTrace();
			}
		instance = null;
	}
	
}
