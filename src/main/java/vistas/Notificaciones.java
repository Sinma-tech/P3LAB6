package vistas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Notificaciones extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea area;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Notificaciones frame = new Notificaciones();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Notificaciones() {
		setTitle("Notificaciones");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 700, 480);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(26, 188, 156));
		JLabel lblTitulo = new JLabel("NOTIFICACIONES AUTOMÁTICAS (HU-08)");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		area = new JTextArea();
		area.setEditable(false);
		cargarNotificaciones();

		contentPane.add(new JScrollPane(area), BorderLayout.CENTER);

		JPanel pnlInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JButton btnRefrescar = new JButton("Refrescar");
		JButton btnCerrar = new JButton("Cerrar");
		
		btnRefrescar.addActionListener(e -> cargarNotificaciones());
		btnCerrar.addActionListener(e -> dispose());
		
		pnlInferior.add(btnRefrescar);
		pnlInferior.add(btnCerrar);
		contentPane.add(pnlInferior, BorderLayout.SOUTH);
	}
	
	private void cargarNotificaciones() {
		StringBuilder sb = new StringBuilder("Registro de Notificaciones\n\n");
		
		if (DataStore.notificaciones.isEmpty()) {
			sb.append("No hay notificaciones registradas.\n");
		} else {
			for (String notif : DataStore.notificaciones) {
				sb.append(notif).append("\n");
			}
		}
		
		area.setText(sb.toString());
	}
}
