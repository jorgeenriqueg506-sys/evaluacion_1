package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException; // Importación necesaria
import entidad.Colegio;
import util.MySqlDBConexion;

public class ColegioModel {

	// Agregamos 'throws SQLException' para enviar el error exacto a la interfaz
	public int insertaColegio(Colegio obj) throws SQLException {
		int salida = -1;

		String sql = "insert into colegio(nombre, ruc, direccion, fecha_Creacion, distrito, cantidad_Alumnos, estado) values(?,?,?,?,?,?,?)";

		try (Connection conn = MySqlDBConexion.getConexion(); 
			 PreparedStatement pstm = conn.prepareStatement(sql)) {

			pstm.setString(1, obj.getNombre());
			pstm.setString(2, obj.getRuc());
			pstm.setString(3, obj.getDireccion());
			pstm.setDate(4, java.sql.Date.valueOf(obj.getFechaCreacion()));
			pstm.setString(5, obj.getDistrito());
			pstm.setInt(6, obj.getCantidadAlumnos());
			pstm.setInt(7, obj.getEstado());

			salida = pstm.executeUpdate();
		} 
		// Quitamos el try-catch interno para que el error viaje a la vista
		
		return salida;
	}
}