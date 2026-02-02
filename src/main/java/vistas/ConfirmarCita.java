package vistas;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ConfirmarCita extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private final DateTimeFormatter fmtFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // UI
    private JLabel lblTituloEstado;
    private JLabel lblPaciente, lblFecha, lblHora, lblMotivo, lblEstado, lblCodigo;
    private JLabel lblMensaje;

    private JButton btnCancelar, btnReprogramar, btnHistorial, btnNotificaciones, btnVolver;

    private String codigoCita;
    private DataStore.Cita cita;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                // Prueba: cambia por un código real creado desde AgendarCita
                ConfirmarCita frame = new ConfirmarCita("#CITA-2026-00101");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ConfirmarCita(String codigo) {
        this.codigoCita = codigo;

        setTitle("Confirmación de Cita (HU-03)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 720, 560);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        // ======================
        // TÍTULO
        // ======================
        JPanel pnlTitulo = new JPanel(new BorderLayout());
        pnlTitulo.setBackground(new Color(46, 204, 113));
        JLabel lblTitulo = new JLabel("CONFIRMACIÓN DE CITA (HU-03)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(new EmptyBorder(10, 10, 10, 10));
        pnlTitulo.add(lblTitulo, BorderLayout.CENTER);
        contentPane.add(pnlTitulo, BorderLayout.NORTH);

        // ======================
        // CENTRAL
        // ======================
        JPanel pnlCentral = new JPanel();
        pnlCentral.setLayout(new BoxLayout(pnlCentral, BoxLayout.Y_AXIS));
        pnlCentral.setBorder(new EmptyBorder(15, 25, 15, 25));

        lblTituloEstado = new JLabel(" ", SwingConstants.CENTER);
        lblTituloEstado.setFont(new Font("Arial", Font.BOLD, 20));
        lblTituloEstado.setAlignmentX(Component.CENTER_ALIGNMENT);
        pnlCentral.add(lblTituloEstado);
        pnlCentral.add(Box.createVerticalStrut(15));

        JPanel pnlDetalles = new JPanel();
        pnlDetalles.setLayout(new BoxLayout(pnlDetalles, BoxLayout.Y_AXIS));
        pnlDetalles.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(46, 204, 113), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel lblSub = new JLabel("DETALLES DE LA CITA:");
        lblSub.setFont(new Font("Arial", Font.BOLD, 14));
        pnlDetalles.add(lblSub);
        pnlDetalles.add(Box.createVerticalStrut(12));

        lblPaciente = new JLabel();
        lblFecha = new JLabel();
        lblHora = new JLabel();
        lblMotivo = new JLabel();
        lblEstado = new JLabel();
        lblCodigo = new JLabel();

        pnlDetalles.add(lblPaciente);
        pnlDetalles.add(lblFecha);
        pnlDetalles.add(lblHora);
        pnlDetalles.add(lblMotivo);
        pnlDetalles.add(lblEstado);
        pnlDetalles.add(Box.createVerticalStrut(10));
        pnlDetalles.add(lblCodigo);

        pnlCentral.add(pnlDetalles);
        pnlCentral.add(Box.createVerticalStrut(12));

        // Mensaje tipo alerta
        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
        lblMensaje.setAlignmentX(Component.CENTER_ALIGNMENT);
        pnlCentral.add(lblMensaje);

        contentPane.add(new JScrollPane(pnlCentral), BorderLayout.CENTER);

        // ======================
        // BOTONES (conexión entre HU)
        // ======================
        JPanel pnlBotones = new JPanel(new GridLayout(2, 3, 10, 10));
        pnlBotones.setBorder(new EmptyBorder(10, 10, 10, 10));

        btnCancelar = new JButton("HU-04 Cancelar");
        btnReprogramar = new JButton("HU-05 Reprogramar");
        btnHistorial = new JButton("HU-09 Historial");
        btnNotificaciones = new JButton("HU-08 Notificaciones");
        btnVolver = new JButton("Volver al Menú");

        pnlBotones.add(btnCancelar);
        pnlBotones.add(btnReprogramar);
        pnlBotones.add(btnHistorial);
        pnlBotones.add(btnNotificaciones);
        pnlBotones.add(btnVolver);

        contentPane.add(pnlBotones, BorderLayout.SOUTH);

        // Eventos
        btnCancelar.addActionListener(e -> abrirCancelar());
        btnReprogramar.addActionListener(e -> abrirReprogramar());
        btnHistorial.addActionListener(e -> new HistorialCitas().setVisible(true));
        btnNotificaciones.addActionListener(e -> new Notificaciones().setVisible(true));
        btnVolver.addActionListener(e -> {
            // Si quieres volver al menú: new MenuPrincipal(Sesion.rolActual).setVisible(true);
            dispose();
        });

        // Cargar datos reales
        cargarCita();
        aplicarEstadoUI();
    }

    private void cargarCita() {
        cita = DataStore.citasPorCodigo.get(codigoCita);

        if (cita == null) {
            lblTituloEstado.setText("✖ CITA NO ENCONTRADA");
            lblTituloEstado.setForeground(new Color(231, 76, 60));

            lblPaciente.setText("Paciente: -");
            lblFecha.setText("Fecha: -");
            lblHora.setText("Hora: -");
            lblMotivo.setText("Motivo: -");
            lblEstado.setText("Estado: -");
            lblCodigo.setText("Código: " + codigoCita);

            lblMensaje.setText("✖ No existe una cita con ese código. Verifique e intente nuevamente.");
            lblMensaje.setForeground(new Color(231, 76, 60));

            btnCancelar.setEnabled(false);
            btnReprogramar.setEnabled(false);
            return;
        }

        lblPaciente.setText("Paciente: " + cita.paciente);
        lblFecha.setText("Fecha: " + cita.fecha.format(fmtFecha));
        lblHora.setText("Hora: " + cita.hora.toString());
        lblMotivo.setText("Motivo: " + ((cita.motivo == null || cita.motivo.isEmpty()) ? "-" : cita.motivo));
        lblEstado.setText("Estado: " + cita.estado);
        lblCodigo.setText("Código: " + cita.codigo);

        lblMensaje.setText("✔ Cita cargada correctamente");
        lblMensaje.setForeground(new Color(46, 204, 113));
    }

    private void aplicarEstadoUI() {
        if (cita == null) return;

        // Mensaje superior según estado
        String estado = cita.estado == null ? "" : cita.estado.toLowerCase();

        if (estado.contains("cancel")) {
            lblTituloEstado.setText("⚠ CITA CANCELADA");
            lblTituloEstado.setForeground(new Color(231, 76, 60));

            lblMensaje.setText("⚠ Esta cita ya fue cancelada. No se puede reprogramar ni atender.");
            lblMensaje.setForeground(new Color(231, 76, 60));

            btnCancelar.setEnabled(false);
            btnReprogramar.setEnabled(false);
        } else if (estado.contains("atend")) {
            lblTituloEstado.setText("✔ CITA ATENDIDA");
            lblTituloEstado.setForeground(new Color(39, 174, 96));

            lblMensaje.setText("✔ Esta cita ya fue atendida. Se mantiene en historial.");
            lblMensaje.setForeground(new Color(39, 174, 96));

            btnCancelar.setEnabled(false);
            btnReprogramar.setEnabled(false);
        } else if (estado.contains("reprog")) {
            lblTituloEstado.setText("✔ CITA REPROGRAMADA");
            lblTituloEstado.setForeground(new Color(243, 156, 18));

            btnCancelar.setEnabled(true);
            btnReprogramar.setEnabled(true);
        } else {
            // Confirmada
            lblTituloEstado.setText("✔ CITA CONFIRMADA");
            lblTituloEstado.setForeground(new Color(46, 204, 113));

            btnCancelar.setEnabled(true);
            btnReprogramar.setEnabled(true);
        }
    }

    private void abrirCancelar() {
        if (cita == null) return;
        new CancelarCita(cita.codigo).setVisible(true);
        dispose();
    }

    private void abrirReprogramar() {
        if (cita == null) return;
        new ReprogramarCita(cita.codigo).setVisible(true);
        dispose();
    }
}

