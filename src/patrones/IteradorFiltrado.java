/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */

import java.util.Iterator;
import java.util.Set;

public class IteradorFiltrado implements Iterator<Persona> {
    private Iterator<Persona> iteradorBase;
    private Persona siguientePersona;
    private Class<? extends Persona> tipoAFiltrar;

    public IteradorFiltrado(Set<Persona> conjunto, Class<? extends Persona> tipoAFiltrar) {
        this.iteradorBase = conjunto.iterator();
        this.tipoAFiltrar = tipoAFiltrar;
        buscarSiguiente();
    }

    private void buscarSiguiente() {
        siguientePersona = null;
        while (iteradorBase.hasNext()) {
            Persona p = iteradorBase.next();
            if (tipoAFiltrar.isInstance(p)) {
                siguientePersona = p;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return siguientePersona != null;
    }

    @Override
    public Persona next() {
        Persona actual = siguientePersona;
        buscarSiguiente();
        return actual;
    }
}
