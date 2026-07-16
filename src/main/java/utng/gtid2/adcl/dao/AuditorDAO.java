package utng.gtid2.adcl.dao;

import java.beans.Statement;
import java.lang.reflect.Array;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import utng.gtid2.adcl.conexion.ConexionBD;
import utng.gtid2.adcl.modelo.Auditor;

public class AuditorDAO {

    private Auditor mapear1(ResultSet rs) throws SQLException{
        
        Auditor a = new Auditor();
        a.setIdAuditor(rs.getInt("id_auditor"));
        a.setNombreCompleto(rs.getString("bombre_completo"));
        a.setCedulaProfesional(rs.getString("Cedula_profesional"));
        a.setEmail(rs.getString("email"));
        return a;

    }

    public Auditor obtenerPorId(int id) throws SQLException{
        String sql = "SELECT * FROM auditores WHERE id_auditor = ?";
        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql);) {
           ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()) return mapear1(rs);
            }
            
        } 
        return null;
        
    }

        public int insertar(Auditor a) throws SQLException {
    String sql = "INSERT INTO auditores (nombre_completo, cedula_profesional, email) VALUES (?, ?, ?)";
    try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

    ps.setString(1, a.getNombreCompleto());
    ps.setString(2, a.getCedulaProfesional());
    ps.setString(3, a.getEmail());
    ps.executeUpdate();

    try (ResultSet keys = ps.getGeneratedKeys()) {
    if (keys.next()) return keys.getInt(1);
             }
        
        }
        return -1;

        }

    public void Actualizar(Auditor a) throws SQLException{

        String sql = "UPDATE auditores SET nombre_completo = ?,"+"cedula_profesional=?, email=?, WHERE id_auditor=?;";

        try (PreparedStatement ps = ConexionBD.getInstancia().getConexion().prepareStatement(sql)){
            ps.setString(1, a.getNombreCompleto());
            ps.setString(2, a.getCedulaProfesional());
            ps.setString(3, a.getEmail());
            ps.setInt(4, a.getIdAuditor());
            ps.executeUpdate();
        }

    }


    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM auditores WHERE id_auditor = ?";
        try (PreparedStatement ps =
        ConexionBD.getInstancia().getConexion().prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    }
    }
    private Auditor mapear(ResultSet rs) throws SQLException {
        Auditor a = new Auditor();
        a.setIdAuditor(rs.getInt("id_auditor"));
        a.setNombreCompleto(rs.getString("nombre_completo"));
        a.setCedulaProfesional(rs.getString("cedula_profesional"));
        a.setEmail(rs.getString("email"));
    return a;
}

}
