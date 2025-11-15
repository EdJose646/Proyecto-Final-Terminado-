
package app.dao;
import app.db.DBConnection;
import app.model.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class LibroDAO {
    public boolean insert(Libro l){
        String sql = "INSERT INTO libros (titulo, autor_id, categoria_id, anio, stock) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAutorId()>0?l.getAutorId():null);
            ps.setInt(3, l.getCategoriaId()>0?l.getCategoriaId():null);
            ps.setInt(4, l.getAnio());
            ps.setInt(5, l.getStock());
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
    public List<Libro> findAll(){
        List<Libro> list = new ArrayList<>();
        String sql = "SELECT id, titulo, autor_id, categoria_id, anio, stock FROM libros";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                list.add(new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getInt("autor_id"), rs.getInt("categoria_id"), rs.getInt("anio"), rs.getInt("stock")));

            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
    public boolean update(Libro l){
        String sql = "UPDATE libros SET titulo=?, autor_id=?, categoria_id=?, anio=?, stock=? WHERE id=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAutorId());
            ps.setInt(3, l.getCategoriaId());
            ps.setInt(4, l.getAnio());
            ps.setInt(5, l.getStock());
            ps.setInt(6, l.getId());
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
    public boolean delete(int id){
        String sql = "DELETE FROM libros WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate()>0;
        } catch(Exception e){ e.printStackTrace(); return false;}
    }
    public boolean marcarFavorito(int idLibro) {
    String sql = "UPDATE libros SET favorito = 1 WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idLibro);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al marcar favorito: " + e.getMessage());
        return false;
    }
}

    public boolean quitarFavorito(int idLibro) {
    String sql = "UPDATE libros SET favorito = 0 WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idLibro);
        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al quitar favorito: " + e.getMessage());
        return false;
    }
}
public List<Libro> findAllFavoritos() {
    List<Libro> lista = new ArrayList<>();
    String sql = "SELECT * FROM libros WHERE favorito = 1";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Libro libro = new Libro();
            libro.setId(rs.getInt("id"));
            libro.setTitulo(rs.getString("titulo"));
            libro.setAutorId(rs.getInt("autor_id"));
            libro.setCategoriaId(rs.getInt("categoria_id"));
            libro.setAnio(rs.getInt("anio"));
            libro.setStock(rs.getInt("stock"));
            libro.setFavorito(true);

            lista.add(libro);
        }

    } catch (SQLException e) {
        System.out.println("Error listando favoritos: " + e.getMessage());
    }

    return lista;
}

}
