
package app.dao;
import app.db.DBConnection;
import app.model.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CategoriaDAO {
    public boolean insert(Categoria c){
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, c.getNombre());
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
    public List<Categoria> findAll(){
        List<Categoria> list = new ArrayList<>();
        String sql = "SELECT id, nombre FROM categorias";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                list.add(new Categoria(rs.getInt("id"), rs.getString("nombre")));
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
    public boolean update(Categoria c){
        String sql = "UPDATE categorias SET nombre = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getId());
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
    public boolean delete(int id){
        String sql = "DELETE FROM categorias WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
}
