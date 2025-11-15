
package app.ui;
import app.dao.LibroDAO;
import app.dao.AutorDAO;
import app.dao.CategoriaDAO;
import app.model.Libro;
import app.model.Autor;
import app.model.Categoria;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class LibrosForm extends JFrame {
    private JTextField txtTitulo, txtAnio, txtStock;
    private JComboBox<Autor> cbAutores;
    private JComboBox<Categoria> cbCategorias;
    private JButton btnNuevo, btnGuardar, btnModificar, btnEliminar, btnListar;
    private JTable table;
    private LibroDAO dao = new LibroDAO();
    private AutorDAO autorDAO = new AutorDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    public LibrosForm(){
        setTitle("CRUD Libros");
        setSize(820,520);
        setLocationRelativeTo(null);
        setLayout(null);
        JLabel lblTitulo = new JLabel("Título:"); lblTitulo.setBounds(20,20,80,25); add(lblTitulo);
        txtTitulo = new JTextField(); txtTitulo.setBounds(110,20,400,25); add(txtTitulo);
        JLabel lblAutor = new JLabel("Autor:"); lblAutor.setBounds(20,60,80,25); add(lblAutor);
        cbAutores = new JComboBox<>(); cbAutores.setBounds(110,60,220,25); add(cbAutores);
        JLabel lblCat = new JLabel("Categoría:"); lblCat.setBounds(340,60,80,25); add(lblCat);
        cbCategorias = new JComboBox<>(); cbCategorias.setBounds(420,60,220,25); add(cbCategorias);
        JLabel lblAnio = new JLabel("Año:"); lblAnio.setBounds(20,100,80,25); add(lblAnio);
        txtAnio = new JTextField(); txtAnio.setBounds(110,100,100,25); add(txtAnio);
        JLabel lblStock = new JLabel("Stock:"); lblStock.setBounds(220,100,80,25); add(lblStock);
        txtStock = new JTextField(); txtStock.setBounds(300,100,100,25); add(txtStock);
        btnNuevo = new JButton("Nuevo"); btnNuevo.setBounds(540,20,90,25); add(btnNuevo);
        btnGuardar = new JButton("Guardar"); btnGuardar.setBounds(540,60,90,25); add(btnGuardar);
        btnModificar = new JButton("Modificar"); btnModificar.setBounds(640,20,100,25); add(btnModificar);
        btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(640,60,100,25); add(btnEliminar);
        btnListar = new JButton("Listar"); btnListar.setBounds(740,20,70,25); add(btnListar);
        table = new JTable();
        JScrollPane sp = new JScrollPane(table); sp.setBounds(20,140,780,340); add(sp);
        btnListar.addActionListener(e -> listar());
        btnNuevo.addActionListener(e -> limpiar());
        btnGuardar.addActionListener(e -> guardar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        table.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                int r = table.getSelectedRow();
                if(r>=0){
                    txtTitulo.setText(table.getValueAt(r,1).toString());
                    // buscar autores/categorias por id y seleccionar...
                }
            }
        });
        cargarCombos();
        listar();
    }
    private void cargarCombos(){
        cbAutores.removeAllItems();
        cbCategorias.removeAllItems();
        List<Autor> autores = autorDAO.findAll();
        for(Autor a: autores) cbAutores.addItem(a);
        List<Categoria> cats = categoriaDAO.findAll();
        for(Categoria c: cats) cbCategorias.addItem(c);
    }
    private void limpiar(){ txtTitulo.setText(""); txtAnio.setText(""); txtStock.setText(""); if(cbAutores.getItemCount()>0) cbAutores.setSelectedIndex(0); if(cbCategorias.getItemCount()>0) cbCategorias.setSelectedIndex(0); }
    private void listar(){
        List<Libro> lista = dao.findAll();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Título","Autor_ID","Categoria_ID","Año","Stock"},0);
        for(Libro l: lista) model.addRow(new Object[]{l.getId(), l.getTitulo(), l.getAutorId(), l.getCategoriaId(), l.getAnio(), l.getStock()});
        table.setModel(model);
    }
    private void guardar(){
        String titulo = txtTitulo.getText().trim();
        if(titulo.isEmpty()){ JOptionPane.showMessageDialog(this,"Ingrese título"); return; }
        Autor sa = (Autor)cbAutores.getSelectedItem();
        Categoria sc = (Categoria)cbCategorias.getSelectedItem();
        int autorId = sa!=null?sa.getId():0;
        int catId = sc!=null?sc.getId():0;
        int anio = 0; int stock = 0;
        try{ anio = Integer.parseInt(txtAnio.getText().trim()); } catch(Exception ex){}
        try{ stock = Integer.parseInt(txtStock.getText().trim()); } catch(Exception ex){}
        Libro l = new Libro(0,titulo,autorId,catId,anio,stock);
        boolean ok = dao.insert(l);
        if(ok){ JOptionPane.showMessageDialog(this,"Guardado"); listar(); limpiar(); } else JOptionPane.showMessageDialog(this,"Error");
    }
    private void modificar(){
        int r = table.getSelectedRow();
        if(r<0){ JOptionPane.showMessageDialog(this,"Seleccione fila"); return; }
        int id = Integer.parseInt(table.getValueAt(r,0).toString());
        String titulo = txtTitulo.getText().trim();
        Autor sa = (Autor)cbAutores.getSelectedItem();
        Categoria sc = (Categoria)cbCategorias.getSelectedItem();
        int autorId = sa!=null?sa.getId():0;
        int catId = sc!=null?sc.getId():0;
        int anio = 0; int stock = 0;
        try{ anio = Integer.parseInt(txtAnio.getText().trim()); } catch(Exception ex){}
        try{ stock = Integer.parseInt(txtStock.getText().trim()); } catch(Exception ex){}
        Libro l = new Libro(id,titulo,autorId,catId,anio,stock);
        boolean ok = dao.update(l);
        if(ok){ JOptionPane.showMessageDialog(this,"Modificado"); listar(); } else JOptionPane.showMessageDialog(this,"Error");
    }
    private void eliminar(){
        int r = table.getSelectedRow();
        if(r<0){ JOptionPane.showMessageDialog(this,"Seleccione fila"); return; }
        int id = Integer.parseInt(table.getValueAt(r,0).toString());
        int conf = JOptionPane.showConfirmDialog(this,"¿Eliminar registro?","Confirmar",JOptionPane.YES_NO_OPTION);
        if(conf==JOptionPane.YES_OPTION){
            boolean ok = dao.delete(id);
            if(ok){ JOptionPane.showMessageDialog(this,"Eliminado"); listar(); } else JOptionPane.showMessageDialog(this,"Error");
        }
    }
}
