
package app.dao;

import app.db.DBConnection;
import app.model.Usuario;
import app.db.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {
    public Usuario findByUsername(String username){
        String sql = "SELECT id, username, password_hash, salt, rol, estado FROM usuarios WHERE username = ?";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, username);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    u.setSalt(rs.getString("salt"));
                    u.setRol(rs.getString("rol"));
                    u.setEstado(rs.getBoolean("estado"));
                    return u;
                }
            }
        } catch(Exception e){ e.printStackTrace(); }
        return null;
    }

    public boolean insert(String username, String plainPassword, String rol, boolean estado){
        String salt = PasswordUtil.generateSalt();
        String hash = PasswordUtil.hashPassword(plainPassword, salt);
        String sql = "INSERT INTO usuarios (username, password_hash, salt, rol, estado) VALUES (?, ?, ?, ?, ?)";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, username);
            ps.setString(2, hash);
            ps.setString(3, salt);
            ps.setString(4, rol);
            ps.setBoolean(5, estado);
            return ps.executeUpdate() > 0;
        } catch(Exception e){ e.printStackTrace(); return false; }
    }
}
