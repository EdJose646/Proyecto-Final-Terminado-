
package app.dao;
import app.db.DBConnection;
import app.model.AcercaDe;
import java.sql.*;
public class AcercaDeDAO {
    public AcercaDe find(){
        String sql = "SELECT id, carne, nombres, numero_carne, foto_path, proyecto, version, fecha FROM acerca_de LIMIT 1";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            if(rs.next()){
                AcercaDe a = new AcercaDe();
                a.setId(rs.getInt("id"));
                a.setCarne(rs.getString("carne"));
                a.setNombres(rs.getString("nombres"));
                a.setNumeroCarne(rs.getString("numero_carne"));
                a.setFotoPath(rs.getString("foto_path"));
                a.setProyecto(rs.getString("proyecto"));
                a.setVersion(rs.getString("version"));
                a.setFecha(rs.getString("fecha"));
                return a;
            }
        } catch(Exception e){ e.printStackTrace(); }
        return null;
    }
    public boolean saveOrUpdate(AcercaDe a){
        AcercaDe existente = find();
        if(existente==null){
            String sql = "INSERT INTO acerca_de (carne, nombres, numero_carne, foto_path, proyecto, version, fecha) VALUES (?,?,?,?,?,?,?)";
            try(Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, a.getCarne());
                ps.setString(2, a.getNombres());
                ps.setString(3, a.getNumeroCarne());
                ps.setString(4, a.getFotoPath());
                ps.setString(5, a.getProyecto());
                ps.setString(6, a.getVersion());
                ps.setString(7, a.getFecha());
                return ps.executeUpdate()>0;
            } catch(Exception e){ e.printStackTrace(); return false;}
        } else {
            String sql = "UPDATE acerca_de SET carne=?, nombres=?, numero_carne=?, foto_path=?, proyecto=?, version=?, fecha=? WHERE id=?";
            try(Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, a.getCarne());
                ps.setString(2, a.getNombres());
                ps.setString(3, a.getNumeroCarne());
                ps.setString(4, a.getFotoPath());
                ps.setString(5, a.getProyecto());
                ps.setString(6, a.getVersion());
                ps.setString(7, a.getFecha());
                ps.setInt(8, existente.getId());
                return ps.executeUpdate()>0;
            } catch(Exception e){ e.printStackTrace(); return false;}
        }
    }
}
