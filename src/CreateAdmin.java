import app.dao.UsuarioDAO;
public class CreateAdmin {
    public static void main(String[] args){
        UsuarioDAO dao = new UsuarioDAO();
        boolean ok = dao.insert("admin", "1234567", "admin", true);
        if(ok) System.out.println("Admin creado correctamente.");
        else System.out.println("No se pudo crear admin (ya existe o error).");
    }
}
