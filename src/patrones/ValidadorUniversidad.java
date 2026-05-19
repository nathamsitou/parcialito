/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */

public class ValidadorUniversidad implements Visitante {
    private StringBuilder resultadoLog = new StringBuilder();

    @Override
    public void visitar(Estudiante estudiante) {
       
        if (estudiante.getNombres().isEmpty() || estudiante.getDireccion().isEmpty() || estudiante.getTelefonos().isEmpty()) {
            resultadoLog.append(" NOTIFICACIÓN: El estudiante [")
                        .append(estudiante.getCodigo()).append("] tiene datos incompletos.\n");
        } else {
            resultadoLog.append(" Estudiante [").append(estudiante.getCodigo()).append("] validado correctamente.\n");
        }
    }

    @Override
    public void visitar(Docente docente) {
       
        if (docente.getCodigo().length() > 4) {
            resultadoLog.append(" ERROR: El docente [").append(docente.getNombres())
                        .append("] tiene un código inválido (Mayor a 4 dígitos: ").append(docente.getCodigo()).append(").\n");
        } else {
            resultadoLog.append(" Docente [").append(docente.getCodigo()).append("] validado correctamente.\n");
        }
    }

    public String getResultado() {
        return resultadoLog.toString();
    }
    
    public void limpiarLog() {
        resultadoLog.setLength(0);
    }
}
