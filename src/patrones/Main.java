/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */

public class Main {
    public static void main(String[] args) {
        
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                VistaUniversidad vista = new VistaUniversidad();
                ControladorUniversidad controlador = new ControladorUniversidad(vista);
                vista.setVisible(true);
            }
        });
    }
}
