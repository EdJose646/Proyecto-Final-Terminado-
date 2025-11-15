
package app.ui;
import app.model.Usuario;
import javax.swing.*;
public class MainMenu extends JFrame {
    private Usuario usuario;
    public MainMenu(Usuario u){
        this.usuario = u;
        setTitle("Menú Principal - Usuario: " + u.getUsername());
        setSize(700,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JMenuBar mb = new JMenuBar();
        JMenu menuFile = new JMenu("Archivo");
        JMenuItem miLogout = new JMenuItem("Cerrar sesión");
        JMenuItem miSalir = new JMenuItem("Salir");
        menuFile.add(miLogout);
        menuFile.addSeparator();
        menuFile.add(miSalir);

        JMenu menuHelp = new JMenu("Ayuda");
        JMenuItem miAcerca = new JMenuItem("Acerca de");
        menuHelp.add(miAcerca);

        mb.add(menuFile);
        mb.add(menuHelp);
        setJMenuBar(mb);

        JButton btnAutores = new JButton("Autores"); btnAutores.setBounds(20,30,140,40); add(btnAutores);
        JButton btnCategorias = new JButton("Categorías"); btnCategorias.setBounds(180,30,140,40); add(btnCategorias);
        JButton btnLibros = new JButton("Libros"); btnLibros.setBounds(340,30,140,40); add(btnLibros);

        btnAutores.addActionListener(e -> new AutoresForm().setVisible(true));
        btnCategorias.addActionListener(e -> new CategoriasForm().setVisible(true));
        btnLibros.addActionListener(e -> new LibrosForm().setVisible(true));
        miSalir.addActionListener(e -> System.exit(0));
        miLogout.addActionListener(e -> { new LoginForm().setVisible(true); dispose(); });
        miAcerca.addActionListener(e -> new AcercaDeForm().setVisible(true));
    }
}
