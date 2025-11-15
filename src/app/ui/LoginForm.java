
package app.ui;

import app.dao.UsuarioDAO;
import app.db.PasswordUtil;
import app.model.Usuario;

import javax.swing.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnCrearAdmin;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public LoginForm(){
        setTitle("Login - Proyecto Final");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(380,220);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblUser = new JLabel("Usuario:"); lblUser.setBounds(20,20,80,25); add(lblUser);
        txtUsername = new JTextField(); txtUsername.setBounds(110,20,240,25); add(txtUsername);

        JLabel lblPass = new JLabel("Contraseña:"); lblPass.setBounds(20,60,80,25); add(lblPass);
        txtPassword = new JPasswordField(); txtPassword.setBounds(110,60,240,25); add(txtPassword);

        btnLogin = new JButton("Entrar"); btnLogin.setBounds(110,100,100,30); add(btnLogin);
        btnCrearAdmin = new JButton("Crear admin"); btnCrearAdmin.setBounds(220,100,130,30); add(btnCrearAdmin);

        btnLogin.addActionListener(e -> doLogin());
        btnCrearAdmin.addActionListener(e -> crearAdmin());
    }

    private void crearAdmin(){
        String u = JOptionPane.showInputDialog(this, "Usuario admin:");
        if(u==null || u.trim().isEmpty()) return;
        String p = JOptionPane.showInputDialog(this, "Contraseña admin:");
        if(p==null || p.trim().isEmpty()) return;
        boolean ok = usuarioDAO.insert(u.trim(), p.trim(), "admin", true);
        if(ok) JOptionPane.showMessageDialog(this,"Admin creado");
        else JOptionPane.showMessageDialog(this,"Error al crear admin (ya existe?)");
    }

    private void doLogin(){
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        if(user.isEmpty() || pass.isEmpty()){
            JOptionPane.showMessageDialog(this,"Ingrese usuario y contraseña");
            return;
        }
        Usuario u = usuarioDAO.findByUsername(user);
        if(u==null){ JOptionPane.showMessageDialog(this,"Usuario no encontrado"); return; }
        String computed = PasswordUtil.hashPassword(pass, u.getSalt());
        if(computed.equals(u.getPasswordHash()) && u.isEstado()){
            JOptionPane.showMessageDialog(this,"Bienvenido "+u.getUsername());
            MainMenu menu = new MainMenu(u);
            menu.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,"Credenciales inválidas o usuario inactivo");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
