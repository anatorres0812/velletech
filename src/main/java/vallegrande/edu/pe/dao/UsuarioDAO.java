package dao;

import config.Conexion;
import java.sql.*;

public class UsuarioDAO {

    public boolean login(String u, String p) {

        String sql = "SELECT * FROM usuarios WHERE usuario=? AND password=?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            return false;
        }
    }
}