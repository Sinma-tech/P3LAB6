package vistas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class EvitarSolapamientos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				EvitarSolapamientos frame = new EvitarSolapamientos();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public EvitarSolapamientos() {
		setTitle("Evitar Solapamientos");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 720, 450);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(192, 57, 43));
		JLabel lblTitulo = new JLabel("VALIDACIÓN DE SOLAPAMIENTOS (HU-11)");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlCentral = new JPanel();
		pnlCentral.setLayout(new BoxLayout(pnlCentral, BoxLayout.Y_AXIS));
		pnlCentral.setBorder(new EmptyBorder(20, 30, 20, 30));

		pnlCentral.add(new JLabel("Regla: Bloquea horarios ocupados."));
		pnlCentral.add(Box.createVerticalStrut(10));

		JTextArea area = new JTextArea(10, 40);
		area.setEditable(false);
		area.setText(
				"Ejemplo (Solo UI):\n\n"
				+ "Intento de crear cita: 22/01/2026 - 10:00\n"
				+ "Resultado: ✖ Horario ocupado, no se puede agendar.\n\n"
				+ "Intento de crear cita: 22/01/2026 - 11:00\n"
				+ "Resultado: ✔ Horario disponible, se puede agendar.\n"
		);

		pnlCentral.add(new JScrollPane(area));
		contentPane.add(pnlCentral, BorderLayout.CENTER);
	}
}
