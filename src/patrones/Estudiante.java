/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */
public class Estudiante extends Persona{

    public Estudiante(String codigo, String nombres, String direccion) {
        super(codigo, nombres, direccion);
    }

    @Override
    public void aceptar(Visitante visitante) {
     visitante.visitar(this);
    }
    
}
