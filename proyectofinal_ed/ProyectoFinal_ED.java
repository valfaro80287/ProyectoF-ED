/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectofinal_ed;
import javax.swing.JOptionPane;

/**
 *
 * @author valer
 */
public class ProyectoFinal_ED {

    public static void main(String[] args) {
        int opcion;

        JOptionPane.showMessageDialog(null, "Bienvenido al sistema");

        do {
            String menu = "1. Gestionar Llegada de Pacientes\n2. Ayuda\n3. Salir";
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            if (opcion == 1) {
                JOptionPane.showMessageDialog(null, "");
            } else if (opcion == 2) {
                JOptionPane.showMessageDialog(null, "");
            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
            } else {
                JOptionPane.showMessageDialog(null, "Opcion inválida. Intente de nuevo.");
            }

        } while (opcion != 3);
    }
    }

