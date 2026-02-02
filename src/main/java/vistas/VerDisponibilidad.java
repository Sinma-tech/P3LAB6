package vistas;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VerDisponibilidad extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JFormattedTextField txtFechaInicio, txtFechaFin;
	private JPanel pnlCalendario;
	private JLabel lblActualizacion;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				VerDisponibilidad frame = new VerDisponibilidad();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public VerDisponibilidad() {
		setTitle("Consultar Disponibilidad de Horarios");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		// Título
		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(52, 152, 219));
		JLabel lblTitulo = new JLabel("CONSULTAR DISPONIBILIDAD DE HORARIOS");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		// Panel central
		JPanel pnlCentral = new JPanel(new BorderLayout(10, 10));
		pnlCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Filtros
		JPanel pnlFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
		pnlFiltros.setBorder(BorderFactory.createTitledBorder("Filtros de Búsqueda"));

		pnlFiltros.add(new JLabel("Fecha Inicio:"));
		txtFechaInicio = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtFechaInicio.setColumns(10);
		txtFechaInicio.setValue(new Date());
		pnlFiltros.add(txtFechaInicio);

		pnlFiltros.add(new JLabel("Fecha Fin:"));
		txtFechaFin = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtFechaFin.setColumns(10);
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 7);
		txtFechaFin.setValue(cal.getTime());
		pnlFiltros.add(txtFechaFin);

		JButton btnBuscar = new JButton("Buscar Disponibilidad");
		btnBuscar.setBackground(new Color(52, 152, 219));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.addActionListener(e -> actualizarDisponibilidad());
		pnlFiltros.add(btnBuscar);

		pnlCentral.add(pnlFiltros, BorderLayout.NORTH);

		// Calendario semanal
		pnlCalendario = new JPanel(new BorderLayout());
		pnlCalendario.setBorder(BorderFactory.createTitledBorder("Calendario Semanal"));
		crearCalendarioSemanal();
		pnlCentral.add(pnlCalendario, BorderLayout.CENTER);

		contentPane.add(pnlCentral, BorderLayout.CENTER);

		// Panel inferior
		JPanel pnlInferior = new JPanel(new BorderLayout());

		JPanel pnlNavegacion = new JPanel(new FlowLayout());
		JButton btnAnterior = new JButton("⟵ Semana Anterior");
		JButton btnSiguiente = new JButton("Semana Siguiente ⟶");
		pnlNavegacion.add(btnAnterior);
		pnlNavegacion.add(btnSiguiente);
		pnlInferior.add(pnlNavegacion, BorderLayout.NORTH);

		lblActualizacion = new JLabel("🔄 Última actualización: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
		lblActualizacion.setHorizontalAlignment(SwingConstants.CENTER);
		pnlInferior.add(lblActualizacion, BorderLayout.CENTER);

		contentPane.add(pnlInferior, BorderLayout.SOUTH);
	}

	private void crearCalendarioSemanal() {
		JPanel grid = new JPanel(new GridLayout(9, 6, 5, 5));
		grid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		String[] dias = {"", "LUN", "MAR", "MIÉ", "JUE", "VIE"};
		String[] horarios = {"08:00", "09:00", "10:00", "11:00", "14:00", "15:00", "16:00", "17:00"};

		for (String dia : dias) {
			JLabel lbl = new JLabel(dia, SwingConstants.CENTER);
			lbl.setFont(new Font("Arial", Font.BOLD, 12));
			grid.add(lbl);
		}

		Random rand = new Random();
		for (String horario : horarios) {
			grid.add(new JLabel(horario, SwingConstants.CENTER));
			for (int i = 1; i < dias.length; i++) {
				boolean disponible = rand.nextBoolean();
				JLabel lbl = new JLabel(disponible ? "✓" : "✗", SwingConstants.CENTER);
				lbl.setOpaque(true);
				lbl.setBackground(disponible ? new Color(212, 237, 218) : new Color(248, 215, 218));
				lbl.setForeground(disponible ? new Color(21, 87, 36) : new Color(114, 28, 36));
				lbl.setFont(new Font("Arial", Font.BOLD, 14));
				lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
				grid.add(lbl);
			}
		}

		JPanel pnlLeyenda = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JLabel lblDisp = new JLabel("✓ Disponible");
		lblDisp.setForeground(new Color(21, 87, 36));
		JLabel lblOcup = new JLabel("✗ Ocupado");
		lblOcup.setForeground(new Color(114, 28, 36));
		pnlLeyenda.add(new JLabel("Leyenda:  "));
		pnlLeyenda.add(lblDisp);
		pnlLeyenda.add(new JLabel("    "));
		pnlLeyenda.add(lblOcup);

		pnlCalendario.removeAll();
		pnlCalendario.add(grid, BorderLayout.CENTER);
		pnlCalendario.add(pnlLeyenda, BorderLayout.SOUTH);
		pnlCalendario.revalidate();
		pnlCalendario.repaint();
	}

	private void actualizarDisponibilidad() {
		crearCalendarioSemanal();
		lblActualizacion.setText("🔄 Última actualización: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
	}
}
