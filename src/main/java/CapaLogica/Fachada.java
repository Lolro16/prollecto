/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;
import CapaPersistencia.PersistenciaPersona;
import CapaException.personaException;

/**
 *
 * @author Lorenzo Zipitria y Osvaldo Gonzalez
 */
public class Fachada {
    public void guardarpersona (Persona perso) throws Exception {
    PersistenciaPersona pers = new PersistenciaPersona();
    pers.guardarpersona(perso);
    
}

public Persona buscarCi(String ci)throws Exception{
Persona per = new Persona();
PersistenciaPersona pers = new PersistenciaPersona();
per=pers.buscarCi(ci);
return per;
}
public void eliminarPersona (String ci)throws Exception{
PersistenciaPersona pers = new PersistenciaPersona();
pers.eliminarPersona(ci);

}
public void registrarUsuario(Login login) throws Exception {
        PersistenciaPersona pers = new PersistenciaPersona();
        pers.registrarUsuario(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String Nombre, String Contrasenia) throws Exception {
        PersistenciaPersona pers = new PersistenciaPersona();
        return pers.iniciarSesion(Nombre, Contrasenia);
    }
}
