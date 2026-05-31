package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySqlDBConexion {

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static Connection getConexion() {
		Connection salida = null;
		try {
			// Conexión directa a tu BD 'evaluacion'
			salida = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/evaluacion?serverTimezone=America/Lima", 
					"root", 
					"mysql");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return salida;
	}
}