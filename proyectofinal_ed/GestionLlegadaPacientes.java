package com.mycompany.proyectofinal_ed;

import java.util.Date;
import javax.swing.JOptionPane;

public class GestionLlegadaPacientes {

    private ColaPacientes colaRegular;
    private ColaPacientes colaPreferencial;
    private int contadorFicha;          // Secuencia unica para ambos tipos de ficha.
    private int preferencialesSeguidos; // Lleva el control de la regla 2 preferenciales : 1 regular.

    public GestionLlegadaPacientes() {
        this.colaRegular = new ColaPacientes();
        this.colaPreferencial = new ColaPacientes();
        this.contadorFicha = 0;
        this.preferencialesSeguidos = 0;
    }

    public void mostrarMenu() {
        int opcion = 0;
        do {
            String menu = "Gestionar Llegada de Pacientes\n\n"
                    + "1. Seleccionar Ficha\n"
                    + "2. Atender Paciente\n"
                    + "3. Abandonar Cola de Pacientes\n"
                    + "4. Mostrar Fichas Pendientes\n"
                    + "5. Mostrar Quejas recibidas\n"
                    + "6. Regresar";

            String entrada = JOptionPane.showInputDialog(menu);
            if (entrada == null) {
                return;
            }

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opcion inválida. Intente de nuevo.");
                continue;
            }

            if (opcion == 1) {
                seleccionarFicha();
            } else if (opcion == 2) {
                atenderPaciente();
            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, "Funcionalidad en desarrollo.");
            } else if (opcion == 4) {
                JOptionPane.showMessageDialog(null, "Funcionalidad en desarrollo.");
            } else if (opcion == 5) {
                JOptionPane.showMessageDialog(null, "Funcionalidad en desarrollo.");
            } else if (opcion == 6) {
                JOptionPane.showMessageDialog(null, "Regresando al menú principal...");
            } else {
                JOptionPane.showMessageDialog(null, "Opcion inválida. Intente de nuevo.");
            }
        } while (opcion != 6);
    }

    public void seleccionarFicha() {
        String tipo = JOptionPane.showInputDialog("Seleccione el tipo de cliente:\n1. Paciente Regular\n2. Paciente Preferencial");
        if (tipo == null) {
            return;
        }
        if (!tipo.equals("1") && !tipo.equals("2")) {
            JOptionPane.showMessageDialog(null, "Tipo de cliente inválido.");
            return;
        }

        String cedula = JOptionPane.showInputDialog("Ingrese el número de cédula del paciente:");
        if (cedula == null) {
            return;
        }
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del paciente:");
        if (nombre == null) {
            return;
        }

        contadorFicha = contadorFicha + 1;
        String numeroFicha;
        if (tipo.equals("1")) {
            numeroFicha = "R" + contadorFicha;
        } else {
            numeroFicha = "P" + contadorFicha;
        }

        Paciente paciente = new Paciente(numeroFicha, cedula, nombre, new Date());

        if (tipo.equals("1")) {
            colaRegular.encolarPaciente(paciente);
        } else {
            colaPreferencial.encolarPaciente(paciente);
        }

        JOptionPane.showMessageDialog(null, "Su número de ficha es la: " + numeroFicha);
    }

    public void atenderPaciente() {
        if (colaRegular.estaVacia() && colaPreferencial.estaVacia()) {
            JOptionPane.showMessageDialog(null, "No hay pacientes en espera.");
            return;
        }

        try {
            Paciente atendido;

            if (colaPreferencial.estaVacia()) {
                atendido = colaRegular.desencolarPaciente();
            } else if (colaRegular.estaVacia()) {
                atendido = colaPreferencial.desencolarPaciente();
            } else {
                if (preferencialesSeguidos < 2) {
                    atendido = colaPreferencial.desencolarPaciente();
                    preferencialesSeguidos = preferencialesSeguidos + 1;
                } else {
                    atendido = colaRegular.desencolarPaciente();
                    preferencialesSeguidos = 0;
                }
            }

            JOptionPane.showMessageDialog(null, "Ficha # " + atendido.getNumeroFicha()
                    + " con cédula " + atendido.getCedula() + " pasar a consulta médica.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public ColaPacientes getColaRegular() {
        return colaRegular;
    }

    public void setColaRegular(ColaPacientes colaRegular) {
        this.colaRegular = colaRegular;
    }

    public ColaPacientes getColaPreferencial() {
        return colaPreferencial;
    }

    public void setColaPreferencial(ColaPacientes colaPreferencial) {
        this.colaPreferencial = colaPreferencial;
    }

    public int getContadorFicha() {
        return contadorFicha;
    }

    public void setContadorFicha(int contadorFicha) {
        this.contadorFicha = contadorFicha;
    }

    public int getPreferencialesSeguidos() {
        return preferencialesSeguidos;
    }

    public void setPreferencialesSeguidos(int preferencialesSeguidos) {
        this.preferencialesSeguidos = preferencialesSeguidos;
    }
}
