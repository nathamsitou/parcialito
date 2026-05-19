/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones;

/**
 *
 * @author natha
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VistaUniversidad extends JFrame {
    public JTextArea txtConsola = new JTextArea(15, 50);
    public JTextField txtCodigo = new JTextField(10);
    public JTextField txtNombres = new JTextField(15);
    public JTextField txtDireccion = new JTextField(15);
    public JTextField txtTelefono = new JTextField(10);
    public JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Estudiante", "Docente"});
    
    public JButton btnAgregar = new JButton("Agregar Persona");
    public JButton btnRecorrerEstudiantes = new JButton("Recorrer Estudiantes (Iterator 1)");
    public JButton btnRecorrerDocentes = new JButton("Recorrer Docentes (Iterator 2)");
    public JButton btnValidarTodo = new JButton("Validar Todo (Visitor)");

    public VistaUniversidad() {
        setTitle("Sistema Universitario xd");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

      
        JPanel pnlForm = new JPanel(new GridLayout(5, 2, 5, 5));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Datos Persona"));
        pnlForm.add(new JLabel("Tipo:")); pnlForm.add(cbTipo);
        pnlForm.add(new JLabel("Código:")); pnlForm.add(txtCodigo);
        pnlForm.add(new JLabel("Nombres:")); pnlForm.add(txtNombres);
        pnlForm.add(new JLabel("Dirección:")); pnlForm.add(txtDireccion);
        pnlForm.add(new JLabel("Teléfono:")); pnlForm.add(txtTelefono);

       
        JPanel pnlBotones = new JPanel(new FlowLayout());
        pnlBotones.add(btnAgregar);
        pnlBotones.add(btnRecorrerEstudiantes);
        pnlBotones.add(btnRecorrerDocentes);
        pnlBotones.add(btnValidarTodo);

       
        txtConsola.setEditable(false);
        txtConsola.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtConsola);

        add(pnlForm, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(pnlBotones, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    
    public void botonAgregarListener(ActionListener listen) { btnAgregar.addActionListener(listen); }
    public void botonEstudiantesListener(ActionListener listen) { btnRecorrerEstudiantes.addActionListener(listen); }
    public void botonDocentesListener(ActionListener listen) { btnRecorrerDocentes.addActionListener(listen); }
    public void botonValidarListener(ActionListener listen) { btnValidarTodo.addActionListener(listen); }
}
