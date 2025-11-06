/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaPersistencia;

import CapaException.personaException;
import CapaLogica.Login;
import CapaLogica.Persona;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Lorenzo Zipitria y Osvaldo Gonzalez
 */
public class PersistenciaPersona {

    private static final String SQLGuardar = ("INSERT INTO proyecto.persona (ci,nombre,apellido,tarea,grupo,hora,fechaInicio,fechaFin) VALUES (?,?,?,?,?,?,?,?)");
    private static final String SQLBuscar = ("SELECT * FROM proyecto.persona where ci=?");
    private static final String SQLEliminar = ("DELETE FROM persona WHERE ci=?");
    private static final String SQL_REGISTRAR = ("INSERT INTO proyecto.usuario(Nombre, contrasena) VALUES (?, ?)");
    private static final String SQL_INICIAR_SESION = ("SELECT * FROM proyecto.usuario WHERE nombre = ? AND contrasena = ?");
    public Conexion conex = new Conexion();
    public PreparedStatement PS;
    public ResultSet rs;

    public void registrarUsuario(Login login) throws Exception {
        try {
            Connection con = conex.getConnection();
            PS = con.prepareStatement(SQL_REGISTRAR);
            PS.setString(1, login.getNombre());
            PS.setString(2, login.getContrasena());
            
            int resultado = PS.executeUpdate();

            if (resultado <= 0) {
                throw new Exception("No se pudo registrar el usuario.");
            }
            con.close();
        } catch (SQLException e) {
            throw new Exception("Error al registrar usuario: " + e.getMessage());
        }
    }

    // Método para validar usuario y contraseña
    public boolean iniciarSesion(String Nombre, String contrasena) throws Exception {
        boolean valido = false;
        try {
            Connection con = conex.getConnection();
            PS = con.prepareStatement(SQL_INICIAR_SESION);
            PS.setString(1, Nombre);
            PS.setString(2, contrasena);
            rs = PS.executeQuery();

            if (rs.next()) {
                valido = true; // usuario encontrado
            }
            con.close();
        } catch (SQLException e) {
            throw new Exception("Error al validar inicio de sesión: " + e.getMessage());
        }
        return valido;
    }

    public void guardarpersona(Persona pers) throws Exception {
        try {
            int resultado = 0;

            Connection con = conex.getConnection();

            PS = (PreparedStatement) con.prepareStatement(SQLGuardar);
            PS.setString(1, pers.getci());
            PS.setString(2, pers.getNombre());
            PS.setString(3, pers.getApellido());
            PS.setString(4, pers.getTarea());
            PS.setString(5, pers.getGrupo());
            PS.setString(6, pers.getHora());
            PS.setString(7, pers.getFechaInicio());
            PS.setString(8, pers.getFechaFin());

            resultado = PS.executeUpdate();

        } catch (SQLException e) {
        }
    }

    public Persona buscarCi(String ci) throws Exception {
        Persona persona = new Persona();
        try {
            Connection con;
            con = conex.getConnection();
            PS = (PreparedStatement) con.prepareStatement(SQLBuscar);
            PS.setString(1, ci);
            rs = PS.executeQuery();
            if (rs.next()) {
                String Ci = rs.getString("CI");
                String nombre = rs.getString("Nombre");
                String apellido = rs.getString("Apellido");
                String tarea = rs.getString("Tarea");
                String grupo = rs.getString("Grupo");
                String hora = rs.getString("Hora");
                String fechaInicio = rs.getString("FechaInicio");
                String fechaFin = rs.getString("FechaFin");
                persona.setci(Ci);
                persona.setNombre(nombre);
                persona.setApellido(apellido);
                persona.setTarea(tarea);
                persona.setGrupo(grupo);
                persona.setHora(hora);
                persona.setFechaInicio(fechaInicio);
                persona.setFechaFin(fechaFin);

            }

        } catch (SQLException e) {
            throw new personaException("No se conecto");
        }
        return persona;
       
    }



public void eliminarPersona(String ci) throws Exception{
    try {
        String Eliminacion=null;
        Connection conexion;
        conexion=conex.getConnection();
        PS=conexion.prepareStatement(SQLEliminar);
        PS.setString(1, ci);
        int resultado= PS.executeUpdate();
        
        if(rs.next()) {
            Eliminacion = "Persona Eliminada";
        }else {
            Eliminacion = "La persona que desea eliminar no se encuentra";
        }
        conexion.close();
    } catch (Exception e) {
        System.out.println(e);
    }
}
}

    