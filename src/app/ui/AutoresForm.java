
package app.ui;
import app.dao.AutorDAO;
import app.model.Autor;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;
public class AutoresForm extends JFrame {
    private JTextField txtNombre, txtNacionalidad;
    private JButton btnNuevo, btnGuardar, btnModificar, btnEliminar, btnListar;
    private JTable table;
    private AutorDAO dao = new AutorDAO();
    public AutoresForm(){
        setTitle("CRUD Autores");
        setSize(720,480);
        setLocationRelativeTo(null);
        setLayout(null);
        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setBounds(20,20,80,25); add(lblNombre);
        txtNombre = new JTextField(); txtNombre.setBounds(110,20,240,25); add(txtNombre);
        JLabel lblNac = new JLabel("Nacionalidad:"); lblNac.setBounds(20,60,100,25); add(lblNac);
        txtNacionalidad = new JTextField(); txtNacionalidad.setBounds(110,60,240,25); add(txtNacionalidad);
        btnNuevo = new JButton("Nuevo"); btnNuevo.setBounds(370,20,90,25); add(btnNuevo);
        btnGuardar = new JButton("Guardar"); btnGuardar.setBounds(370,60,90,25); add(btnGuardar);
        btnModificar = new JButton("Modificar"); btnModificar.setBounds(470,20,100,25); add(btnModificar);
        btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(470,60,100,25); add(btnEliminar);
        btnListar = new JButton("Listar"); btnListar.setBounds(580,20,90,25); add(btnListar);
        table = new JTable();
        JScrollPane sp = new JScrollPane(table); sp.setBounds(20,110,660,320); add(sp);
        btnListar.addActionListener(e -> listar());
        btnNuevo.addActionListener(e -> limpiar());
        btnGuardar.addActionListener(e -> guardar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        table.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                int r = table.getSelectedRow();
                if(r>=0){
                    txtNombre.setText(table.getValueAt(r,1).toString());
                    txtNacionalidad.setText(table.getValueAt(r,2).toString());
                }
            }
        });
        listar();
    }
    private void limpiar(){ txtNombre.setText(""); txtNacionalidad.setText(""); }
    private void listar(){
        List<Autor> lista = dao.findAll();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre","Nacionalidad"},0);
        for(Autor a: lista) model.addRow(new Object[]{a.getId(), a.getNombre(), a.getNacionalidad()});
        table.setModel(model);
    }
    private void guardar(){
        String nombre = txtNombre.getText().trim();
        String nac = txtNacionalidad.getText().trim();
        if(nombre.isEmpty()||nac.isEmpty()){ JOptionPane.showMessageDialog(this,"Complete todos los campos"); return; }
        boolean ok = dao.insert(new Autor(0,nombre,nac));
        if(ok){ JOptionPane.showMessageDialog(this,"Guardado"); listar(); limpiar(); }
        else JOptionPane.showMessageDialog(this,"Error al guardar");
    }
    private void modificar(){
        int r = table.getSelectedRow();
        if(r<0){ JOptionPane.showMessageDialog(this,"Seleccione fila a modificar"); return; }
        int id = Integer.parseInt(table.getValueAt(r,0).toString());
        String nombre = txtNombre.getText().trim(); String nac = txtNacionalidad.getText().trim();
        if(nombre.isEmpty()||nac.isEmpty()){ JOptionPane.showMessageDialog(this,"Complete todos los campos"); return; }
        boolean ok = dao.update(new Autor(id,nombre,nac));
        if(ok){ JOptionPane.showMessageDialog(this,"Modificado"); listar(); limpiar(); } else JOptionPane.showMessageDialog(this,"Error al modificar");
    }
    private void eliminar(){
        int r = table.getSelectedRow();
        if(r<0){ JOptionPane.showMessageDialog(this,"Seleccione fila a eliminar"); return; }
        int id = Integer.parseInt(table.getValueAt(r,0).toString());
        int conf = JOptionPane.showConfirmDialog(this,"¿Eliminar registro?","Confirmar",JOptionPane.YES_NO_OPTION);
        if(conf==JOptionPane.YES_OPTION){
            boolean ok = dao.delete(id);
            if(ok){ JOptionPane.showMessageDialog(this,"Eliminado"); listar(); limpiar(); } else JOptionPane.showMessageDialog(this,"Error al eliminar");
        }
    }
}
