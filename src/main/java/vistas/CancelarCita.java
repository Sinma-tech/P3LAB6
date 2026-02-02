package vistas;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CancelarCita extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtCodigo;
	private JPanel pnlInfoCita;
	private JTextArea txtMotivoCancelacion;
	private JLabel lblEstado;
	private JLabel lblPaciente, lblFecha, lblHora, lblMotivo;
	private JLabel lblMensaje;

	private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private DataStore.Cita citaActual;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				CancelarCita frame = new CancelarCita();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public CancelarCita() {
		setTitle("Cancelar Cita Médica");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 700, 600);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(231, 76, 60));
		JLabel lblTitulo = new JLabel("CANCELAR CITA MÉDICA");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlCentral = new JPanel();
		pnlCentral.setLayout(new BoxLayout(pnlCentral, BoxLayout.Y_AXIS));
		pnlCentral.setBorder(new EmptyBorder(15, 20, 15, 20));

		// Buscar
		JPanel pnlBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlBuscar.setBorder(BorderFactory.createTitledBorder("Buscar Cita"));
		pnlBuscar.add(new JLabel("Código de Cita:"));
		txtCodigo = new JTextField(20);
		pnlBuscar.add(txtCodigo);

		JButton btnBuscar = new JButton("🔍 Buscar");
		btnBuscar.addActionListener(e -> buscar());
		pnlBuscar.add(btnBuscar);

		pnlCentral.add(pnlBuscar);
		pnlCentral.add(Box.createVerticalStrut(10));

		// Mensaje
		lblMensaje = new JLabel(" ", SwingConstants.CENTER);
		lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
		pnlCentral.add(lblMensaje);

		pnlCentral.add(Box.createVerticalStrut(10));

		// Info cita
		pnlInfoCita = new JPanel();
		pnlInfoCita.setLayout(new BoxLayout(pnlInfoCita, BoxLayout.Y_AXIS));
		pnlInfoCita.setBorder(BorderFactory.createTitledBorder("Información de la Cita"));
		pnlInfoCita.setVisible(false);

		lblPaciente = new JLabel();
		lblFecha = new JLabel();
		lblHora = new JLabel();
		lblMotivo = new JLabel();
		lblEstado = new JLabel();

		pnlInfoCita.add(lblPaciente);
		pnlInfoCita.add(lblFecha);
		pnlInfoCita.add(lblHora);
		pnlInfoCita.add(lblMotivo);
		pnlInfoCita.add(lblEstado);

		pnlCentral.add(pnlInfoCita);
		pnlCentral.add(Box.createVerticalStrut(15));

		// Motivo cancelación
		JPanel pnlMotivo = new JPanel();
		pnlMotivo.setLayout(new BoxLayout(pnlMotivo, BoxLayout.Y_AXIS));
		pnlMotivo.setBorder(BorderFactory.createTitledBorder("Motivo de Cancelación (opcional)"));

		txtMotivoCancelacion = new JTextArea(3, 40);
		txtMotivoCancelacion.setLineWrap(true);
		txtMotivoCancelacion.setWrapStyleWord(true);

		pnlMotivo.add(new JScrollPane(txtMotivoCancelacion));
		pnlCentral.add(pnlMotivo);

		contentPane.add(new JScrollPane(pnlCentral), BorderLayout.CENTER);

		// Botones
		JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
		JButton btnCerrar = new JButton("Cerrar");
		JButton btnCancelar = new JButton("Sí, Cancelar Cita");

		btnCerrar.addActionListener(e -> dispose());
		btnCancelar.setBackground(new Color(231, 76, 60));
		btnCancelar.setForeground(Color.WHITE);

		btnCancelar.addActionListener(e -> cancelar());

		pnlBotones.add(btnCerrar);
		pnlBotones.add(btnCancelar);
		contentPane.add(pnlBotones, BorderLayout.SOUTH);
	}

	private void buscar() {
		lblMensaje.setText(" ");
		String codigo = txtCodigo.getText().trim();
		if (codigo.isEmpty()) {
			lblMensaje.setText("✖ Ingrese el código de la cita");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		citaActual = DataStore.citasPorCodigo.get(codigo);
		if (citaActual == null) {
			pnlInfoCita.setVisible(false);
			lblMensaje.setText("✖ No se encontró una cita con ese código");
			lblMensaje.setForeground(new Color(231, 76, 60));
			revalidate();
			repaint();
			return;
		}

		lblPaciente.setText("Paciente: " + citaActual.paciente);
		lblFecha.setText("Fecha: " + citaActual.fecha.format(fmt));
		lblHora.setText("Hora: " + citaActual.hora.toString());
		lblMotivo.setText("Motivo: " + (citaActual.motivo == null || citaActual.motivo.isEmpty() ? "-" : citaActual.motivo));
		lblEstado.setText("Estado: " + citaActual.estado);

		pnlInfoCita.setVisible(true);
		revalidate();
		repaint();
	}

	private void cancelar() {
		if (citaActual == null) {
			lblMensaje.setText("✖ Primero busque una cita");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		int r = JOptionPane.showConfirmDialog(
				this,
				"¿Está completamente seguro de cancelar esta cita?",
				"Confirmar Cancelación",
				JOptionPane.YES_NO_OPTION
		);

		if (r != JOptionPane.YES_OPTION) return;

		boolean ok = CitasService.cancelar(citaActual.codigo);
		if (!ok) {
			lblMensaje.setText("✖ No se pudo cancelar (ya cancelada o no existe)");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		lblMensaje.setText("✔ Cita cancelada exitosamente. El horario está nuevamente disponible");
		lblMensaje.setForeground(new Color(46, 204, 113));

		// refresca datos
		citaActual = DataStore.citasPorCodigo.get(citaActual.codigo);
		buscar();
	}
	public CancelarCita(String codigo) {
	    this();
	    txtCodigo.setText(codigo);
	    buscar();
	}

}

