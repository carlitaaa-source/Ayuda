package procesos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import modelo.Usuario;
import util.MysqlConexion; 

public class GestionUsuario {

    public Usuario validarLogin(String email, String contrasena) {
        Usuario usuario = null;
        try {
            Connection con = MysqlConexion.getConexion();
            String sql = "SELECT * FROM TB_USUARIOS WHERE email=? AND contrasena_hash=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setUsuario_id(rs.getString("usuario_id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setEmail(rs.getString("email"));
                usuario.setFecha_nacimiento(rs.getDate("fecha_nacimiento"));
                usuario.setCelular(rs.getString("celular"));
                usuario.setDni(rs.getString("dni"));
                usuario.setContrasena_hash(rs.getString("contrasena_hash"));
                usuario.setRol(rs.getString("rol"));
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuario;
    }
}
