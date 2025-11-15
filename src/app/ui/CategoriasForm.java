
package app.ui;
import app.dao.CategoriaDAO;
import app.model.Categoria;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class CategoriasForm extends JFrame {
    private JTextField txtNombre;
    private JButton btnNuevo, btnGuardar, btnModificar, btnEliminar, btnListar;
    private JTable table;
    private CategoriaDAO dao = new CategoriaDAO();
    public CategoriasForm(){
        setTitle("CRUD Categorías");
        setSize(640,480);
        setLocationRelativeTo(null);
        setLayout(null);
        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setBounds(20,20,80,25); add(lblNombre);
        txtNombre = new JTextField(); txtNombre.setBounds(110,20,300,25); add(txtNombre);
        btnNuevo = new JButton("Nuevo"); btnNuevo.setBounds(430,20,90,25); add(btnNuevo);
        btnGuardar = new JButton("Guardar"); btnGuardar.setBounds(430,60,90,25); add(btnGuardar);
        btnModificar = new JButton("Modificar"); btnModificar.setBounds(530,20,90,25); add(btnModificar);
        btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(530,60,90,25); add(btnEliminar);
        table = new JTable();
        JScrollPane sp = new JScrollPane(table); sp.setBounds(20,110,600,320); add(sp);
        btnListar = new JButton("Listar"); btnListar.setBounds(20,60,80,25); add(btnListar);
        btnListar.addActionListener(e -> listar());
        btnNuevo.addActionListener(e -> txtNombre.setText(""));
        btnGuardar.addActionListener(e -> guardar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        table.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                int r = table.getSelectedRow();
                if(r>=0) txtNombre.setText(table.getValueAt(r,1).toString());
            }
        });
        listar();
    }
    private void listar(){
        List<Categoria> lista = dao.findAll();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre"},0);
        for(Categoria c: lista) model.addRow(new Object[]{c.getId(), c.getNombre()});
        table.setModel(model);
    }
    private void guardar(){
        String nombre = txtNombre.getText().trim();
        if(nombre.isEmpty()){ JOptionPane.showMessageDialog(this,"Ingrese nombre"); return; }
        boolean ok = dao.insert(new Categoria(0,nombre));
        if(ok){ JOptionPane.showMessageDialog(this,"Guardado"); listar(); txtNombre.setText(""); } else JOptionPane.showMessageDialog(this,"Error");
    }
    private void modificar(){
        int r = table.getSelectedRow();
        if(r<0){ JOptionPane.showMessageDialog(this,"Seleccione fila"); return; }
        int id = Integer.parseInt(table.getValueAt(r,0).toString());
        String nombre = txtNombre.getText().trim();
        if(nombre.isEmpty()){ JOptionPane.showMessageDialog(this,"Ingrese nombre"); return; }
        boolean ok = dao.update(new Categoria(id,nombre));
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
