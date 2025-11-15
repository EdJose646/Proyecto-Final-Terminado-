
package app.ui;
import app.dao.AcercaDeDAO;
import app.model.AcercaDe;
import javax.swing.*;
import java.awt.*;
import java.io.File;
public class AcercaDeForm extends JFrame {
    private JTextField txtCarne, txtNombres, txtNumeroCarne, txtProyecto, txtVersion, txtFecha;
    private JLabel lblFoto;
    private String fotoPath = null;
    private AcercaDeDAO dao = new AcercaDeDAO();
    public AcercaDeForm(){
        setTitle("Acerca de");
        setSize(640,420);
        setLocationRelativeTo(null);
        setLayout(null);
        JLabel lbl1 = new JLabel("Carné:"); lbl1.setBounds(20,20,80,25); add(lbl1);
        txtCarne = new JTextField(); txtCarne.setBounds(110,20,200,25); add(txtCarne);
        JLabel lbl2 = new JLabel("Nombres:"); lbl2.setBounds(20,60,80,25); add(lbl2);
        txtNombres = new JTextField(); txtNombres.setBounds(110,60,200,25); add(txtNombres);
        JLabel lbl3 = new JLabel("Número carné:"); lbl3.setBounds(20,100,100,25); add(lbl3);
        txtNumeroCarne = new JTextField(); txtNumeroCarne.setBounds(110,100,200,25); add(txtNumeroCarne);
        JLabel lblProyecto = new JLabel("Proyecto:"); lblProyecto.setBounds(20,140,80,25); add(lblProyecto);
        txtProyecto = new JTextField(); txtProyecto.setBounds(110,140,200,25); add(txtProyecto);
        JLabel lblVersion = new JLabel("Versión:"); lblVersion.setBounds(20,180,80,25); add(lblVersion);
        txtVersion = new JTextField(); txtVersion.setBounds(110,180,200,25); add(txtVersion);
        JLabel lblFecha = new JLabel("Fecha:"); lblFecha.setBounds(20,220,80,25); add(lblFecha);
        txtFecha = new JTextField(); txtFecha.setBounds(110,220,200,25); add(txtFecha);
        JButton btnCargarFoto = new JButton("Cargar foto"); btnCargarFoto.setBounds(340,20,140,30); add(btnCargarFoto);
        lblFoto = new JLabel(); lblFoto.setBounds(340,60,260,240); lblFoto.setBorder(BorderFactory.createEtchedBorder()); add(lblFoto);
        JButton btnGuardar = new JButton("Guardar"); btnGuardar.setBounds(340,320,140,30); add(btnGuardar);
        btnCargarFoto.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            int r = fc.showOpenDialog(this);
            if(r==JFileChooser.APPROVE_OPTION){
                File f = fc.getSelectedFile();
                fotoPath = f.getAbsolutePath();
                ImageIcon icon = new ImageIcon(new ImageIcon(fotoPath).getImage().getScaledInstance(lblFoto.getWidth(), lblFoto.getHeight(), Image.SCALE_SMOOTH));
                lblFoto.setIcon(icon);
            }
        });
        btnGuardar.addActionListener(e -> {
            AcercaDe a = new AcercaDe();
            a.setCarne(txtCarne.getText().trim());
            a.setNombres(txtNombres.getText().trim());
            a.setNumeroCarne(txtNumeroCarne.getText().trim());
            a.setProyecto(txtProyecto.getText().trim());
            a.setVersion(txtVersion.getText().trim());
            a.setFecha(txtFecha.getText().trim());
            a.setFotoPath(fotoPath);
            boolean ok = dao.saveOrUpdate(a);
            if(ok) JOptionPane.showMessageDialog(this,"Guardado");
            else JOptionPane.showMessageDialog(this,"Error al guardar");
        });
        AcercaDe existente = dao.find();
        if(existente!=null){
            txtCarne.setText(existente.getCarne());
            txtNombres.setText(existente.getNombres());
            txtNumeroCarne.setText(existente.getNumeroCarne());
            txtProyecto.setText(existente.getProyecto());
            txtVersion.setText(existente.getVersion());
            txtFecha.setText(existente.getFecha());
            fotoPath = existente.getFotoPath();
            if(fotoPath!=null && !fotoPath.isEmpty()){
                ImageIcon icon = new ImageIcon(new ImageIcon(fotoPath).getImage().getScaledInstance(lblFoto.getWidth(), lblFoto.getHeight(), Image.SCALE_SMOOTH));
                lblFoto.setIcon(icon);
            }
        }
    }
}
