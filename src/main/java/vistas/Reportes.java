package vistas;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Reportes extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JFormattedTextField txtDesde, txtHasta;
	private JTable tabla;
	private DefaultTableModel modelo;
	private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Reportes frame = new Reportes();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Reportes() {
		setTitle("Reportes");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 950, 560);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(44, 62, 80));
		JLabel lblTitulo = new JLabel("REPORTES POR RANGO DE FECHAS (HU-12)");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		pnlFiltros.setBorder(BorderFactory.createTitledBorder("Filtros"));

		pnlFiltros.add(new JLabel("Desde:"));
		txtDesde = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtDesde.setColumns(10);
		txtDesde.setValue(new Date());
		pnlFiltros.add(txtDesde);

		pnlFiltros.add(new JLabel("Hasta:"));
		txtHasta = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
		txtHasta.setColumns(10);
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, 1);
		txtHasta.setValue(cal.getTime());
		pnlFiltros.add(txtHasta);

		JButton btnGenerar = new JButton("Generar Reporte");
		btnGenerar.setBackground(new Color(44, 62, 80));
		btnGenerar.setForeground(Color.WHITE);
		btnGenerar.addActionListener(e -> generarReporte());
		pnlFiltros.add(btnGenerar);

		contentPane.add(pnlFiltros, BorderLayout.WEST);

		modelo = new DefaultTableModel(
				new String[] {"Estado", "Cantidad"}, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tabla = new JTable(modelo);
		contentPane.add(new JScrollPane(tabla), BorderLayout.CENTER);
	}
	
	private void generarReporte() {
		try {
			String textoDesde = txtDesde.getText().trim();
			String textoHasta = txtHasta.getText().trim();
			
			LocalDate desde = LocalDate.parse(textoDesde, fmt);
			LocalDate hasta = LocalDate.parse(textoHasta, fmt);
			
			List<DataStore.Cita> citas = DataStore.obtenerCitasPorRango(desde, hasta);
			
			Map<String, Integer> conteo = new HashMap<>();
			conteo.put("Confirmada", 0);
			conteo.put("Atendida", 0);
			conteo.put("Cancelada", 0);
			conteo.put("Reprogramada", 0);
			
			for (DataStore.Cita c : citas) {
				conteo.put(c.estado, conteo.getOrDefault(c.estado, 0) + 1);
			}
			
			modelo.setRowCount(0);
			modelo.addRow(new Object[] {"Confirmadas", conteo.get("Confirmada")});
			modelo.addRow(new Object[] {"Atendidas", conteo.get("Atendida")});
			modelo.addRow(new Object[] {"Canceladas", conteo.get("Cancelada")});
			modelo.addRow(new Object[] {"Reprogramadas", conteo.get("Reprogramada")});
			modelo.addRow(new Object[] {"TOTAL", citas.size()});
			
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, 
				"Error al generar reporte. Verifique el formato de fechas (dd/MM/yyyy)", 
				"Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}