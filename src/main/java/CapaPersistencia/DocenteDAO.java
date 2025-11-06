/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaPersistencia;

import CapaException.BDException;
import CapaLogica.Persona;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Bienvenidos
 */
public class DocenteDAO {
    public List<Persona> listarDocentesConInasistencia() throws BDException, SQLException{
    List<Persona> lista = new ArrayList<>();
    
    String sql = """
        SELECT ci,
               nombre,
               apellido,
               tarea,
               grupo,
               hora,
               fechaInicio,
               fechaFin
        FROM persona p
        GROUP BY p.ci, p.nombre, p.apellido, p.tarea, p.grupo, p.hora, p.fechaInicio, p.fechaFin
        """;
    
    try (Connection conn = Conexion.getConnection(); 
         PreparedStatement ps = conn.prepareStatement(sql); 
         ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            Persona d = new Persona();
            d.setCi(rs.getString("ci"));
            d.setNombre(rs.getString("nombre"));
            d.setApellido(rs.getString("apellido"));
            d.setTarea(rs.getString("tarea"));
            d.setGrupo(rs.getString("grupo"));
            d.setHora(rs.getString("hora"));
            d.setFechaInicio(rs.getString("fechaInicio"));
            d.setFechaFin(rs.getString("fechaFin"));
            lista.add(d);
        }
    }
    return lista;
}
}
