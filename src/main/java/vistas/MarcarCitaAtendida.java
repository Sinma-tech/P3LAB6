package vistas;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class MarcarCitaAtendida extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblMensaje;

    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MarcarCitaAtendida() {
        setTitle("Marcar Cita Atendida (HU-10)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 540);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10,10));
        contentPane.setBorder(new EmptyBorder(10,10,10,10));
        setContentPane(contentPane);

        JPanel pnlTitulo = new JPanel();
        pnlTitulo.setBackground(new Color(39, 174, 96));
        JLabel lblTitulo = new JLabel("MARCAR CITA COMO ATENDIDA (HU-10)");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        pnlTitulo.add(lblTitulo);
        contentPane.add(pnlTitulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new String[]{"Código","Paciente","Fecha","Hora","Motivo","Estado"}, 0){
            @Override public boolean isCellEditable(int r, int c){ return false; }
        };
        tabla = new JTable(modelo);
        contentPane.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel pnlInf = new JPanel(new BorderLayout(10,10));
        JPanel pnlBtns = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton btnAtendida = new JButton("Marcar como Atendida");
        JButton btnRefrescar = new JButton("Refrescar");

        pnlBtns.add(btnAtendida);
        pnlBtns.add(btnRefrescar);

        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));

        btnRefrescar.addActionListener(e -> cargar());

        btnAtendida.addActionListener(e -> {
            int row = tabla.getSelectedRow();
            if (row < 0) {
                lblMensaje.setText("✖ Seleccione una cita de la tabla");
                lblMensaje.setForeground(new Color(231, 76, 60));
                return;
            }
            String codigo = (String) modelo.getValueAt(row, 0);
            boolean ok = CitasService.marcarAtendida(codigo);
            if (!ok) {
                lblMensaje.setText("✖ No se pudo marcar atendida (cancelada o no existe)");
                lblMensaje.setForeground(new Color(231, 76, 60));
                return;
            }
            lblMensaje.setText("✔ Cita marcada como Atendida");
            lblMensaje.setForeground(new Color(39, 174, 96));
            cargar();
        });

        pnlInf.add(pnlBtns, BorderLayout.NORTH);
        pnlInf.add(lblMensaje, BorderLayout.CENTER);
        contentPane.add(pnlInf, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (DataStore.Cita c : DataStore.obtenerTodasLasCitas()) {
            // Personal normalmente trabaja con Confirmadas/Reprogramadas
            if ("Cancelada".equalsIgnoreCase(c.estado)) continue;
            modelo.addRow(new Object[]{
                    c.codigo, c.paciente, c.fecha.format(fmt), c.hora.toString(),
                    (c.motivo == null || c.motivo.isEmpty()) ? "-" : c.motivo,
                    c.estado
            });
        }
    }
}

