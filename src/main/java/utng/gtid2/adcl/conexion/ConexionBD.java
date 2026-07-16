package utng.gtid2.adcl.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * PUNTO UNICO DE ARRANQUE DE 
 * LA CONECCION A LA BASE DE DATOS
 * DATOS DJBC HACIA POSTGRESQL
 * ConexionBD
 */

public class ConexionBD {
    private static ConexionBD instancia;
    private static final String URL="jdbc:postgresql://localhost:5432/auditoriasdb";
    private static final String USUARIO="admin";
    private static final String CONTRASEÑA="236236";

    private Connection conexion;

    private ConexionBD()throws SQLException {
        conexion = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA);
    }
    public static synchronized ConexionBD getInstancia()throws SQLException {

        if (instancia == null || instancia.conexion == null || instancia.conexion.isClosed())
        {
            instancia = new ConexionBD();
        }return instancia;

    }

    public Connection getConexion() {
        return conexion;

    }
    
    public static void cerrar(){
        try {
        if (instancia != null && instancia.conexion != null && 
            !instancia.conexion.isClosed()){

            instancia.conexion.close();
        } 
        } catch (SQLException e) {
            System.err.println("ERROR AL CERRAR LA CONEXION PAPU D:"+e.getMessage());
        }
    }
}   
