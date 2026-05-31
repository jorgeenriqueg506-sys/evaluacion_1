package vista;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import entidad.Colegio;
import model.ColegioModel;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class FrmRegistraColegio extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtRuc;
	private JTextField txtDireccion;
	private JTextField txtFechaCreacion;
	private JTextField txtDistrito;
	private JTextField txtCantidadAlumnos;
	private JTextField txtEstado;
	private JButton btnRegistrar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmRegistraColegio frame = new FrmRegistraColegio();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmRegistraColegio() {
		setTitle("Registrar Colegio");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 400);
		setLocationRelativeTo(null); // Centra la ventana en la pantalla

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("REGISTRAR COLEGIO");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(150, 11, 220, 30);
		contentPane.add(lblTitulo);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(50, 70, 100, 20);
		contentPane.add(lblNombre);

		JLabel lblRuc = new JLabel("RUC:");
		lblRuc.setBounds(50, 100, 100, 20);
		contentPane.add(lblRuc);

		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setBounds(50, 130, 100, 20);
		contentPane.add(lblDireccion);

		JLabel lblFecha = new JLabel("Fecha Creación (AAAA-MM-DD):");
		lblFecha.setBounds(50, 160, 180, 20);
		contentPane.add(lblFecha);

		JLabel lblDistrito = new JLabel("Distrito:");
		lblDistrito.setBounds(50, 190, 100, 20);
		contentPane.add(lblDistrito);

		JLabel lblCantidad = new JLabel("Cant. Alumnos:");
		lblCantidad.setBounds(50, 220, 100, 20);
		contentPane.add(lblCantidad);

		JLabel lblEstado = new JLabel("Estado (1: Activo / 0: Inactivo):");
		lblEstado.setBounds(50, 250, 180, 20);
		contentPane.add(lblEstado);

		txtNombre = new JTextField();
		txtNombre.setBounds(250, 70, 180, 20);
		contentPane.add(txtNombre);

		txtRuc = new JTextField();
		txtRuc.setBounds(250, 100, 180, 20);
		contentPane.add(txtRuc);

		txtDireccion = new JTextField();
		txtDireccion.setBounds(250, 130, 180, 20);
		contentPane.add(txtDireccion);

		txtFechaCreacion = new JTextField();
		txtFechaCreacion.setBounds(250, 160, 180, 20);
		contentPane.add(txtFechaCreacion);

		txtDistrito = new JTextField();
		txtDistrito.setBounds(250, 190, 180, 20);
		contentPane.add(txtDistrito);

		txtCantidadAlumnos = new JTextField();
		txtCantidadAlumnos.setBounds(250, 220, 180, 20);
		contentPane.add(txtCantidadAlumnos);

		txtEstado = new JTextField();
		txtEstado.setBounds(250, 250, 180, 20);
		contentPane.add(txtEstado);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(190, 300, 120, 25);
		contentPane.add(btnRegistrar);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnRegistrar) {
			registrarColegio();
		}
	}

	private void registrarColegio() {
		// 1. Validación de campos vacíos
		if (txtNombre.getText().trim().isEmpty() || 
			txtRuc.getText().trim().isEmpty() || 
			txtFechaCreacion.getText().trim().isEmpty() || 
			txtCantidadAlumnos.getText().trim().isEmpty() || 
			txtEstado.getText().trim().isEmpty()) {
			
			JOptionPane.showMessageDialog(this, "Por favor, llene todos los campos obligatorios.");
			return;
		}

		try {
			Colegio obj = new Colegio();
			obj.setNombre(txtNombre.getText().trim());
			obj.setRuc(txtRuc.getText().trim());
			obj.setDireccion(txtDireccion.getText().trim());
			obj.setFechaCreacion(LocalDate.parse(txtFechaCreacion.getText().trim()));
			obj.setDistrito(txtDistrito.getText().trim());
			obj.setCantidadAlumnos(Integer.parseInt(txtCantidadAlumnos.getText().trim()));
			obj.setEstado(Integer.parseInt(txtEstado.getText().trim()));

			ColegioModel model = new ColegioModel();
			int result = model.insertaColegio(obj);

			if (result > 0) {
				JOptionPane.showMessageDialog(this, "¡Colegio registrado con éxito!");
				limpiarFormulario();
			} else {
				JOptionPane.showMessageDialog(this, "No se pudo realizar el registro.");
			}

		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(this, "Formato de Fecha incorrecto. Use: AAAA-MM-DD");
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "La cantidad de alumnos y el estado deben ser números enteros.");
		} catch (java.sql.SQLException ex) {
			// ¡AQUÍ ESTÁ LA MAGIA! Esto te mostrará el error real de MySQL en una ventana
			JOptionPane.showMessageDialog(this, "Error de MySQL:\n" + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage());
		}
	}

	private void limpiarFormulario() {
		txtNombre.setText("");
		txtRuc.setText("");
		txtDireccion.setText("");
		txtFechaCreacion.setText("");
		txtDistrito.setText("");
		txtCantidadAlumnos.setText("");
		txtEstado.setText("");
		txtNombre.requestFocus(); // Enfoca el cursor de nuevo en el primer campo
	}
}