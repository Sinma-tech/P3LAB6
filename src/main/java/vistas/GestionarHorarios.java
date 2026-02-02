package vistas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class GestionarHorarios extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTable tabla;
	private DefaultTableModel modelo;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				GestionarHorarios frame = new GestionarHorarios();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public GestionarHorarios() {
		setTitle("Gestionar Horarios");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 520);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(52, 73, 94));
		JLabel lblTitulo = new JLabel("GESTIÓN DE HORARIOS DE ATENCIÓN (HU-06)");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		modelo = new DefaultTableModel(new Object[][] {
				{"Lunes", "08:00", "12:00", "Activo"},
				{"Martes", "08:00", "12:00", "Activo"},
				{"Miércoles", "14:00", "18:00", "Activo"},
		}, new String[] {"Día", "Hora Inicio", "Hora Fin", "Estado"});

		tabla = new JTable(modelo);
		contentPane.add(new JScrollPane(tabla), BorderLayout.CENTER);

		JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
		JButton btnCrear = new JButton("Crear");
		JButton btnEditar = new JButton("Editar");
		JButton btnEliminar = new JButton("Eliminar");

		pnlBotones.add(btnCrear);
		pnlBotones.add(btnEditar);
		pnlBotones.add(btnEliminar);

		contentPane.add(pnlBotones, BorderLayout.SOUTH);
	}
}
