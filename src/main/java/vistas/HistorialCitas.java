package vistas;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class HistorialCitas extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tabla;
    private DefaultTableModel modelo;

    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public HistorialCitas() {
        setTitle("Historial de Citas (HU-09)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 540);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JPanel pnlTitulo = new JPanel();
        pnlTitulo.setBackground(new Color(52, 152, 219));
        JLabel lblTitulo = new JLabel("HISTORIAL DE CITAS (HU-09)");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        pnlTitulo.add(lblTitulo);
        contentPane.add(pnlTitulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"Código","Paciente","Fecha","Hora","Motivo","Estado"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        contentPane.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel pnlInf = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargar());
        pnlInf.add(btnRefrescar);
        contentPane.add(pnlInf, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (DataStore.Cita c : DataStore.obtenerTodasLasCitas()) {
            modelo.addRow(new Object[]{
                    c.codigo,
                    c.paciente,
                    c.fecha.format(fmt),
                    c.hora.toString(),
                    (c.motivo == null || c.motivo.isEmpty()) ? "-" : c.motivo,
                    c.estado
            });
        }
    }
}
