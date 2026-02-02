package vistas;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ReprogramarCita extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtCodigoCita;
	private JFormattedTextField txtNuevaFecha;
	private ButtonGroup grupoHoras;
	private JRadioButton[] radios;
	private JLabel lblMensaje;

	private DataStore.Cita citaActual;

	private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				ReprogramarCita frame = new ReprogramarCita();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public ReprogramarCita() {
		setTitle("Reprogramar Cita");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 720, 520);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(243, 156, 18));
		JLabel lblTitulo = new JLabel("REPROGRAMAR CITA (HU-05)");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlCentral = new JPanel();
		pnlCentral.setLayout(new BoxLayout(pnlCentral, BoxLayout.Y_AXIS));
		pnlCentral.setBorder(new EmptyBorder(15, 25, 15, 25));

		JPanel pnlBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlBuscar.setBorder(BorderFactory.createTitledBorder("Buscar Cita"));
		pnlBuscar.add(new JLabel("Código de Cita:"));
		txtCodigoCita = new JTextField(18);
		pnlBuscar.add(txtCodigoCita);
		JButton btnBuscar = new JButton("🔍 Buscar");
		pnlBuscar.add(btnBuscar);
		pnlCentral.add(pnlBuscar);

		lblMensaje = new JLabel(" ", SwingConstants.CENTER);
		lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
		pnlCentral.add(lblMensaje);

		pnlCentral.add(Box.createVerticalStrut(10));

		JPanel pnlNueva = new JPanel();
		pnlNueva.setLayout(new BoxLayout(pnlNueva, BoxLayout.Y_AXIS));
		pnlNueva.setBorder(BorderFactory.createTitledBorder("Nueva Fecha y Hora"));

		JPanel pnlFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlFecha.add(new JLabel("Nueva Fecha:"));
		txtNuevaFecha = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtNuevaFecha.setColumns(10);
		pnlFecha.add(txtNuevaFecha);
		pnlNueva.add(pnlFecha);

		txtNuevaFecha.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				refrescarHoras();
			}
		});

		JPanel pnlHoras = new JPanel(new GridLayout(1, 4, 12, 0));
		pnlHoras.setBorder(new EmptyBorder(10, 10, 10, 10));

		grupoHoras = new ButtonGroup();
		radios = new JRadioButton[4];
		String[] horasTxt = {"08:00", "09:00", "10:00", "11:00"};
		for (int i = 0; i < horasTxt.length; i++) {
			JRadioButton rb = new JRadioButton(horasTxt[i]);
			rb.setHorizontalAlignment(SwingConstants.CENTER);
			rb.setFont(new Font("Arial", Font.BOLD, 13));
			grupoHoras.add(rb);
			pnlHoras.add(rb);
			radios[i] = rb;
		}

		pnlNueva.add(new JLabel("Seleccione Hora Disponible:", SwingConstants.CENTER));
		pnlNueva.add(pnlHoras);

		pnlCentral.add(pnlNueva);

		contentPane.add(new JScrollPane(pnlCentral), BorderLayout.CENTER);

		JPanel pnlInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
		JButton btnGuardar = new JButton("Guardar Cambios");
		btnGuardar.setBackground(new Color(243, 156, 18));
		btnGuardar.setForeground(Color.WHITE);
		JButton btnCerrar = new JButton("Cerrar");
		pnlInferior.add(btnCerrar);
		pnlInferior.add(btnGuardar);
		contentPane.add(pnlInferior, BorderLayout.SOUTH);

		btnCerrar.addActionListener(e -> dispose());

		btnBuscar.addActionListener(e -> buscar());
		btnGuardar.addActionListener(e -> guardar());
	}

	private void buscar() {
		lblMensaje.setText(" ");
		String codigo = txtCodigoCita.getText().trim();
		if (codigo.isEmpty()) {
			lblMensaje.setText("✖ Ingrese el código de la cita");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		citaActual = DataStore.citasPorCodigo.get(codigo);
		if (citaActual == null) {
			lblMensaje.setText("✖ No se encontró la cita");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		lblMensaje.setText("✔ Cita encontrada: " + citaActual.paciente + " (" + citaActual.fecha + " " + citaActual.hora + ")");
		lblMensaje.setForeground(new Color(46, 204, 113));
		refrescarHoras();
	}

	private void refrescarHoras() {
		LocalDate fecha = parseFechaNueva();
		if (fecha == null) {
			for (JRadioButton rb : radios) rb.setEnabled(false);
			return;
		}

		List<LocalTime> disponibles = CitasService.horasDisponibles(fecha);

		for (JRadioButton rb : radios) {
			LocalTime h = LocalTime.parse(rb.getText());
			boolean ok = disponibles.contains(h);
			rb.setEnabled(ok);
			rb.setForeground(ok ? Color.BLACK : Color.GRAY);
			if (!ok && rb.isSelected()) grupoHoras.clearSelection();
		}
	}

	private void guardar() {
		if (citaActual == null) {
			lblMensaje.setText("✖ Primero busque una cita");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		LocalDate nuevaFecha = parseFechaNueva();
		if (nuevaFecha == null || grupoHoras.getSelection() == null) {
			lblMensaje.setText("✖ Seleccione nueva fecha y hora");
			lblMensaje.setForeground(new Color(231, 76, 60));
			return;
		}

		LocalTime nuevaHora = LocalTime.parse(getHoraSeleccionada());

		boolean ok = CitasService.reprogramar(citaActual.codigo, nuevaFecha, nuevaHora);
		if (!ok) {
			lblMensaje.setText("✖ El horario seleccionado no está disponible, intente con otro");
			lblMensaje.setForeground(new Color(231, 76, 60));
			refrescarHoras();
			return;
		}

		lblMensaje.setText("✔ Cambios guardados correctamente");
		lblMensaje.setForeground(new Color(46, 204, 113));
		refrescarHoras();
	}

	private LocalDate parseFechaNueva() {
		try {
			String t = txtNuevaFecha.getText().trim();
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
	public ReprogramarCita(String codigo) {
	    this();
	    txtCodigoCita.setText(codigo);
	    buscar();
	}

}

