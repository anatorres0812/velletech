package view;

import config.Conexion;

import java.sql.Connection;

public class Reporte {

    public void mostrarReporte() {

        try {

            Connection con = Conexion.getConnection();

            if (con != null) {
                System.out.println("Conexion lista para reporte (sin Jasper)");
            } else {
                System.out.println("Error de conexion");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}