/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.TreeSet;
import java.util.Set;

public class ControladorUniversidad {
    private VistaUniversidad vista;
    private Set<Persona> baseDeDatos; // Punto 01: Estructura TreeSet ordenada automáticamente

    public ControladorUniversidad(VistaUniversidad vista) {
        this.vista = vista;
        this.baseDeDatos = new TreeSet<>(); // Inicializa el árbol ordenado

  
        this.vista.botonAgregarListener(new AgregarPersonaListener());
        this.vista.botonEstudiantesListener(new RecorrerEstudiantesListener());
        this.vista.botonDocentesListener(new RecorrerDocentesListener());
        this.vista.botonValidarListener(new ValidarVisitorListener());
        
        cargarDatosPorDefecto(); 
    }

    private void cargarDatosPorDefecto() {
     
        Docente d1 = new Docente("101", "Ing. Carlos", "Bloque 3");
        baseDeDatos.add(d1);
        
        Estudiante e1 = new Estudiante("A002", "Jonathan Tan", "Calle 19A");
        e1.agregarTelefono("30012345");
        baseDeDatos.add(e1);
        
       
        Docente d2 = new Docente("99999", "Dr. Error de Código", "Oficina 4");
        baseDeDatos.add(d2);
    }

   
    class AgregarPersonaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cod = vista.txtCodigo.getText();
            String nom = vista.txtNombres.getText();
            String dir = vista.txtDireccion.getText();
            String tel = vista.txtTelefono.getText();
            String tipo = (String) vista.cbTipo.getSelectedItem();

            Persona nueva;
            if (tipo.equals("Estudiante")) {
                nueva = new Estudiante(cod, nom, dir);
            } else {
                nueva = new Docente(cod, nom, dir);
            }

            if (!tel.isEmpty()) {
                nueva.agregarTelefono(tel);
            }

            baseDeDatos.add(nueva); // El TreeSet lo ordena solo usando el compareTo de Persona
            vista.txtConsola.append("➕ Agregado al TreeSet: " + tipo + " -> Código: " + cod + "\n");
        }
    }

   
    class RecorrerEstudiantesListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            vista.txtConsola.append("\n=== RECORRIENDO SOLO ESTUDIANTES (ITERATOR 1) ===\n");
            IteradorFiltrado itEstudiantes = new IteradorFiltrado(baseDeDatos, Estudiante.class);
            
            while (itEstudiantes.hasNext()) {
                Persona p = itEstudiantes.next();
                vista.txtConsola.append("Estudiante: " + p.getCodigo() + " - " + p.getNombres() + "\n");
            }
        }
    }


    class RecorrerDocentesListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            vista.txtConsola.append("\n=== RECORRIENDO SOLO DOCENTES (ITERATOR 2) ===\n");
            IteradorFiltrado itDocentes = new IteradorFiltrado(baseDeDatos, Docente.class);
            
            while (itDocentes.hasNext()) {
                Persona p = itDocentes.next();
                vista.txtConsola.append("Docente: " + p.getCodigo() + " - " + p.getNombres() + "\n");
            }
        }
    }

    
    class ValidarVisitorListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            vista.txtConsola.append("\n=== EJECUTANDO VALIDACIONES (PATRON VISITOR) ===\n");
            ValidadorUniversidad validador = new ValidadorUniversidad();

           
            for (Persona p : baseDeDatos) {
                p.aceptar(validador);
            }

            vista.txtConsola.append(validador.getResultado());
        }
    }
}
