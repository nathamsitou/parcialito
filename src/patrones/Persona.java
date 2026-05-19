/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;


import java.util.ArrayList;
import java.util.List;

public abstract class Persona implements ElementoPersona, Comparable<Persona> {
    private String codigo;
    private String nombres;
    private String direccion;
    private List<String> telefonos; 

    public Persona(String codigo, String nombres, String direccion) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.direccion = direccion;
        this.telefonos = new ArrayList<>();
    }

 
    public String getCodigo() { return codigo; }
    public String getNombres() { return nombres; }
    public String getDireccion() { return direccion; }
    public List<String> getTelefonos() { return telefonos; }
    public void agregarTelefono(String tel) { this.telefonos.add(tel); }

    @Override
    public int compareTo(Persona otra) {
        return this.codigo.compareTo(otra.getCodigo()); 
    }
}