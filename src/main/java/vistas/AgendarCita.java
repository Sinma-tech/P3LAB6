package vistas;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AgendarCita extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtNombre, txtTelefono, txtEmail;
	private JTextArea txtMotivo;
	private JFormattedTextField txtFecha;

	private ButtonGroup grupoHorarios;
	private JRadioButton[] radios;
	private JLabel lblMensaje;

	private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				AgendarCita frame = new AgendarCita();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public AgendarCita() {
		setTitle("Sistema de Gestión de Citas en Línea");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 780, 560);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel(new BorderLayout());
		pnlTitulo.setBackground(new Color(41, 128, 185));
		JLabel lblTitulo = new JLabel("Sistema de Gestión de Citas en Línea", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setBorder(new EmptyBorder(10, 10, 10, 10));
		pnlTitulo.add(lblTitulo, BorderLayout.CENTER);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlFormulario = new JPanel();
		pnlFormulario.setLayout(new BoxLayout(pnlFormulario, BoxLayout.Y_AXIS));
		pnlFormulario.setBorder(new EmptyBorder(15, 20, 15, 20));

		// Datos
		JPanel pnlDatos = new JPanel(new GridBagLayout());
		pnlDatos.setBorder(BorderFactory.createTitledBorder("Datos de la Cita"));
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 10, 8, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
		pnlDatos.add(new JLabel("Nombre Completo:"), gbc);
		txtNombre = new JTextField();
		gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1;
		pnlDatos.add(txtNombre, gbc);

		gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
		pnlDatos.add(new JLabel("Teléfono:"), gbc);
		txtTelefono = new JTextField();
		gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1;
		pnlDatos.add(txtTelefono, gbc);

		gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
		pnlDatos.add(new JLabel("Email:"), gbc);
		txtEmail = new JTextField();
		gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1;
		pnlDatos.add(txtEmail, gbc);

		gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
		gbc.anchor = GridBagConstraints.NORTHWEST;
		pnlDatos.add(new JLabel("Motivo de Consulta:"), gbc);

		txtMotivo = new JTextArea(3, 20);
		txtMotivo.setLineWrap(true);
		txtMotivo.setWrapStyleWord(true);
		JScrollPane spMotivo = new JScrollPane(txtMotivo);
		spMotivo.setPreferredSize(new Dimension(200, 90));

		gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1;
		gbc.fill = GridBagConstraints.BOTH;
		pnlDatos.add(spMotivo, gbc);

		pnlFormulario.add(pnlDatos);
		pnlFormulario.add(Box.createVerticalStrut(18));

		// Fecha
		JPanel pnlFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
		JLabel lblFecha = new JLabel("Seleccione Fecha:");
		lblFecha.setFont(new Font("Arial", Font.PLAIN, 13));
		txtFecha = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtFecha.setColumns(12);
		pnlFecha.add(lblFecha);
		pnlFecha.add(txtFecha);
		pnlFormulario.add(pnlFecha);

		// Cuando se cambie la fecha, refresca disponibilidad
		txtFecha.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				refrescarHoras();
			}
		});

		pnlFormulario.add(Box.createVerticalStrut(12));

		JLabel lblHora = new JLabel("Seleccione Hora Disponible:", SwingConstants.CENTER);
		lblHora.setFont(new Font("Arial", Font.BOLD, 13));
		lblHora.setAlignmentX(Component.CENTER_ALIGNMENT);
		pnlFormulario.add(lblHora);
		pnlFormulario.add(Box.createVerticalStrut(10));

		JPanel pnlHorarios = new JPanel(new GridLayout(1, 4, 12, 0));
		pnlHorarios.setBorder(new EmptyBorder(5, 10, 5, 10));
		pnlHorarios.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));

		grupoHorarios = new ButtonGroup();
		radios = new JRadioButton[4];
		String[] horasTxt = {"08:00", "09:00", "10:00", "11:00"};

		for (int i = 0; i < horasTxt.length; i++) {
			JRadioButton rb = new JRadioButton(horasTxt[i]);
			rb.setFont(new Font("Arial", Font.BOLD, 13));
			rb.setHorizontalAlignment(SwingConstants.CENTER);
			rb.setOpaque(true);
			rb.setBackground(new Color(245, 245, 245));
			rb.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
			grupoHorarios.add(rb);
			pnlHorarios.add(rb);
			radios[i] = rb;
		}

		pnlFormulario.add(pnlHorarios);

		JScrollPane scroll = new JScrollPane(pnlFormulario);
		scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
		contentPane.add(scroll, BorderLayout.CENTER);

		// Inferior fijo
		JPanel pnlInferiorFijo = new JPanel(new BorderLayout(10, 10));
		pnlInferiorFijo.setBorder(new EmptyBorder(10, 10, 10, 10));

		JButton btnConfirmar = new JButton("Confirmar Cita");
		btnConfirmar.setFont(new Font("Arial", Font.BOLD, 13));
		btnConfirmar.setBackground(new Color(46, 204, 113));
		btnConfirmar.setForeground(Color.WHITE);
		btnConfirmar.setFocusPainted(false);

		JPanel pnlBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pnlBtn.add(btnConfirmar);
		pnlInferiorFijo.add(pnlBtn, BorderLayout.NORTH);

		JPanel pnlMensajes = new JPanel(new BorderLayout());
		pnlMensajes.setBorder(BorderFactory.createTitledBorder("Mensajes del Sistema"));

		lblMensaje = new JLabel(" ", SwingConstants.CENTER);
		lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
		lblMensaje.setPreferredSize(new Dimension(100, 35));
		pnlMensajes.add(lblMensaje, BorderLayout.CENTER);

		pnlInferiorFijo.add(pnlMensajes, BorderLayout.CENTER);
		contentPane.add(pnlInferiorFijo, BorderLayout.SOUTH);

		// Confirmar (FUNCIONAL)
		btnConfirmar.addActionListener(e -> confirmar());
	}

	private void refrescarHoras() {
		lblMensaje.setText(" ");
		LocalDate fecha = parseFecha();
		if (fecha == null) {
			for (JRadioButton rb : radios) rb.setEnabled(false);
			return;
		}

		// Habilita solo disponibles (HU-01)
		for (JRadioButton rb : radios) {
			LocalTime hora = LocalTime.parse(rb.getText());
			boolean ocupado = DataStore.estaOcupado(fecha, hora);
			rb.setEnabled(!ocupado);
			rb.setForeground(ocupado ? Color.GRAY : Color.BLACK);
			if (ocupado && rb.isSelected()) grupoHorarios.clearSelection();
		}
	}

	private void confirmar() {
		LocalDate fecha = parseFecha();
		if (txtNombre.getText().trim().isEmpty() ||
			txtTelefono.getText().trim().isEmpty() ||
			txtEmail.getText().trim().isEmpty() ||
			fecha == null ||
			grupoHorarios.getSelection() == null) {

			lblMensaje.setText("✖ Complete los campos y seleccione fecha/hora");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		String horaTxt = getHoraSeleccionada();
		LocalTime hora = LocalTime.parse(horaTxt);

		DataStore.Cita cita = CitasService.agendar(
				txtNombre.getText().trim(),
				txtTelefono.getText().trim(),
				txtEmail.getText().trim(),
				txtMotivo.getText().trim(),
				fecha,
				hora
		);

		if (cita == null) {
			lblMensaje.setText("✖ El horario seleccionado no está disponible, intente con otro");
			lblMensaje.setForeground(new Color(231, 76, 60));
			refrescarHoras();
			return;
		}

		lblMensaje.setText("✔ Cita agendada correctamente");
		lblMensaje.setForeground(new Color(46, 204, 113));
		refrescarHoras();

		new ConfirmarCita(cita.codigo).setVisible(true);
		dispose();
		
		
	}

	private LocalDate parseFecha() {
		try {
			String t = txtFecha.getText().trim();
			if (t.isEmpty()) return null;
			return LocalDate.parse(t, fmt);
		} catch (Exception ex) {
			return null;
		}
	}

	private String getHoraSeleccionada() {
		for (JRadioButton rb : radios) {
			if (rb.isSelected()) return rb.getText();
		}
		return null;
	}
}


