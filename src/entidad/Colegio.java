package entidad;

import java.time.LocalDate;
import lombok.Data;

@Data
public class Colegio {
	private int idColegio;
	private String nombre;
	private String ruc;
	private String direccion;
	private LocalDate fechaCreacion; // camelCase para Java
	private String distrito;
	private int cantidadAlumnos;     // camelCase para Java
	private int estado;
}