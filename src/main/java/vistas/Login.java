package vistas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField txtClave;
	private JComboBox<String> cmbRol;
	private JLabel lblMensaje;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Login frame = new Login();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Login() {
		setTitle("Login - Sistema de Citas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 420);
		setLocationRelativeTo(null);

		contentPane = new JPanel(new BorderLayout());
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		JPanel pnlTitulo = new JPanel();
		pnlTitulo.setBackground(new Color(41, 128, 185));
		JLabel lblTitulo = new JLabel("SISTEMA DE GESTIÓN DE CITAS EN LÍNEA");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setForeground(Color.WHITE);
		pnlTitulo.add(lblTitulo);
		contentPane.add(pnlTitulo, BorderLayout.NORTH);

		JPanel pnlCentro = new JPanel();
		pnlCentro.setBorder(new EmptyBorder(25, 40, 25, 40));
		pnlCentro.setLayout(new BoxLayout(pnlCentro, BoxLayout.Y_AXIS));

		JLabel lblSub = new JLabel("INICIAR SESIÓN");
		lblSub.setFont(new Font("Arial", Font.BOLD, 15));
		lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

		pnlCentro.add(lblSub);
		pnlCentro.add(Box.createVerticalStrut(20));

		JPanel pnlForm = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
		pnlForm.add(new JLabel("Usuario:"), gbc);

		txtUsuario = new JTextField();
		gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1;
		pnlForm.add(txtUsuario, gbc);

		gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
		pnlForm.add(new JLabel("Contraseña:"), gbc);

		txtClave = new JPasswordField();
		gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1;
		pnlForm.add(txtClave, gbc);

		gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
		pnlForm.add(new JLabel("Rol:"), gbc);

		cmbRol = new JComboBox<>(new String[] { "Administrador", "Personal", "Usuario" });
		gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1;
		pnlForm.add(cmbRol, gbc);

		pnlCentro.add(pnlForm);
		pnlCentro.add(Box.createVerticalStrut(15));

		lblMensaje = new JLabel(" ", SwingConstants.CENTER);
		lblMensaje.setFont(new Font("Arial", Font.BOLD, 12));
		lblMensaje.setAlignmentX(Component.CENTER_ALIGNMENT);
		pnlCentro.add(lblMensaje);

		pnlCentro.add(Box.createVerticalStrut(10));

		JPanel pnlBtns = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
		JButton btnSalir = new JButton("Salir");
		JButton btnIngresar = new JButton("Ingresar");

		btnIngresar.setBackground(new Color(46, 204, 113));
		btnIngresar.setForeground(Color.WHITE);

		pnlBtns.add(btnSalir);
		pnlBtns.add(btnIngresar);

		pnlCentro.add(pnlBtns);
		contentPane.add(pnlCentro, BorderLayout.CENTER);

		btnSalir.addActionListener(e -> System.exit(0));

		btnIngresar.addActionListener(e -> {
			String usuario = txtUsuario.getText().trim();
			String rol = (String) cmbRol.getSelectedItem();

			if (usuario.isEmpty()) {
				lblMensaje.setText("✖ Ingrese usuario");
				lblMensaje.setForeground(new Color(231, 76, 60));
				return;
			}

			Sesion.usuarioActual = usuario;
			Sesion.rolActual = rol;

			lblMensaje.setText("✓ Acceso permitido");
			lblMensaje.setForeground(new Color(46, 204, 113));

			MenuPrincipal menu = new MenuPrincipal(rol);
			menu.setVisible(true);
			dispose();
		});
	}
}