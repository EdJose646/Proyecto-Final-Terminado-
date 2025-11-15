
package app.dao;

import app.db.DBConnection;
import app.model.Autor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {
    public boolean insert(Autor a){
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            return ps.executeUpdate() > 0;
        } catch(Exception e){ e.printStackTrace(); return false; }
    }
    public List<Autor> findAll(){
        List<Autor> list = new ArrayList<>();
        String sql = "SELECT id, nombre, nacionalidad FROM autores";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                list.add(new Autor(rs.getInt("id"), rs.getString("nombre"), rs.getString("nacionalidad")));
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
    public boolean update(Autor a){
        String sql = "UPDATE autores SET nombre = ?, nacionalidad = ? WHERE id = ?";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            ps.setInt(3, a.getId());
            return ps.executeUpdate() > 0;
        } catch(Exception e){ e.printStackTrace(); return false; }
    }
    public boolean delete(int id){
        String sql = "DELETE FROM autores WHERE id = ?";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch(Exception e){ e.printStackTrace(); return false; }
    }
}
