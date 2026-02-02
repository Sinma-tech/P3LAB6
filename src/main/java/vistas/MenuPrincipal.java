package vistas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MenuPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String rol;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				MenuPrincipal frame = new MenuPrincipal("Administrador");
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public MenuPrincipal(String rol) {
		this.rol = rol;

		setTitle("Menú Principal - " + rol);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 560);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel(new BorderLayout());
		pnlTitulo.setBackground(new Color(52, 152, 219));
		JLabel lblTitulo = new JLabel("MENÚ PRINCIPAL - " + rol, SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setBorder(new EmptyBorder(10, 10, 10, 10));
		pnlTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlOpciones = new JPanel(new GridLayout(4, 3, 12, 12));
		pnlOpciones.setBorder(new EmptyBorder(15, 15, 15, 15));

		JButton btnHU01 = crearBoton("HU-01 Agendar Cita");
		JButton btnHU02 = crearBoton("HU-02 Ver Disponibilidad");
		JButton btnHU03 = crearBoton("HU-03 Confirmar Cita");
		JButton btnHU04 = crearBoton("HU-04 Cancelar Cita");
		JButton btnHU05 = crearBoton("HU-05 Reprogramar Cita");
		JButton btnHU06 = crearBoton("HU-06 Gestionar Horarios");
		JButton btnHU08 = crearBoton("HU-08 Notificaciones");
		JButton btnHU09 = crearBoton("HU-09 Historial de Citas");
		JButton btnHU10 = crearBoton("HU-10 Marcar Cita Atendida");
		JButton btnHU11 = crearBoton("HU-11 Evitar Solapamientos");
		JButton btnHU12 = crearBoton("HU-12 Reportes");

		pnlOpciones.add(btnHU01); pnlOpciones.add(btnHU02); pnlOpciones.add(btnHU03);
		pnlOpciones.add(btnHU04); pnlOpciones.add(btnHU05); pnlOpciones.add(btnHU06);
		pnlOpciones.add(btnHU08); pnlOpciones.add(btnHU09); pnlOpciones.add(btnHU10);
		pnlOpciones.add(btnHU11); pnlOpciones.add(btnHU12);

		contentPane.add(pnlOpciones, BorderLayout.CENTER);

		JPanel pnlInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton btnCerrarSesion = new JButton("Cerrar Sesión");
		pnlInferior.add(btnCerrarSesion);
		contentPane.add(pnlInferior, BorderLayout.SOUTH);

		btnCerrarSesion.addActionListener(e -> {
			new Login().setVisible(true);
			dispose();
		});

		JButton[] todos = {btnHU01,btnHU02,btnHU03,btnHU04,btnHU05,btnHU06,btnHU08,btnHU09,btnHU10,btnHU11,btnHU12};
		for (JButton b : todos) b.setEnabled(false);

		if ("Usuario".equalsIgnoreCase(rol)) {
			btnHU01.setEnabled(true);
			btnHU02.setEnabled(true);
			btnHU03.setEnabled(true);
			btnHU04.setEnabled(true);
			btnHU05.setEnabled(true);
			btnHU09.setEnabled(true);
		} else if ("Personal".equalsIgnoreCase(rol)) {
			btnHU02.setEnabled(true);
			btnHU06.setEnabled(true);
			btnHU10.setEnabled(true);
			btnHU12.setEnabled(true);
		} else {
			for (JButton b : todos) b.setEnabled(true);
		}

		btnHU01.addActionListener(e -> new AgendarCita().setVisible(true));
		btnHU02.addActionListener(e -> new VerDisponibilidad().setVisible(true));
		btnHU03.addActionListener(e -> {
			String codigo = JOptionPane.showInputDialog(this, "Ingrese código de cita:");
			if (codigo != null && !codigo.trim().isEmpty()) {
				new ConfirmarCita(codigo).setVisible(true);
			}
		});
		btnHU04.addActionListener(e -> new CancelarCita().setVisible(true));
		btnHU05.addActionListener(e -> new ReprogramarCita().setVisible(true));
		btnHU06.addActionListener(e -> new GestionarHorarios().setVisible(true));
		btnHU08.addActionListener(e -> new Notificaciones().setVisible(true));
		btnHU09.addActionListener(e -> new HistorialCitas().setVisible(true));
		btnHU10.addActionListener(e -> new MarcarCitaAtendida().setVisible(true));
		btnHU11.addActionListener(e -> new EvitarSolapamientos().setVisible(true));
		btnHU12.addActionListener(e -> new Reportes().setVisible(true));
	}

	private JButton crearBoton(String texto) {
		JButton b = new JButton(texto);
		b.setFont(new Font("Arial", Font.BOLD, 12));
		b.setFocusPainted(false);
		return b;
	}
}