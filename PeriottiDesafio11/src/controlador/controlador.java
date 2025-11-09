/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.modelo;
import vista.frmMain;

public class controlador implements ActionListener {
    private final frmMain vista;
    private final Conversor modelo;

    public ControladorConversor(frmMain vista) {
        this.vista = vista;
        this.modelo = new Conversor();

        // Asignar evento al combo
        this.vista.getCbo().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double tempIngresada = Double.parseDouble(vista.getTxtTempIngresada().getText());
            String convertir = (String) vista.getCbo().getSelectedItem();
            double resultado = 0;

            switch (convertir) {
                case "Celcius a Farenheit":
                    resultado = modelo.celsiusAFahrenheit(tempIngresada);
                    break;
                case "Farenheit a Celcius":
                    resultado = modelo.fahrenheitACelsius(tempIngresada);
                    break;
                default:
                    JOptionPane.showMessageDialog(vista, "Seleccioná una opción válida.");
                    return;
            }

            vista.getTxtTempCalulada().setText(String.format("%.2f", resultado));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingresá una temperatura válida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
