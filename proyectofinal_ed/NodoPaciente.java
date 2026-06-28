package com.mycompany.proyectofinal_ed;

public class NodoPaciente extends Nodo {

    private Paciente paciente;

    public NodoPaciente() {
        super(0);
    }

    public NodoPaciente(Paciente paciente) {
        super(0);
        this.paciente = paciente;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
}
