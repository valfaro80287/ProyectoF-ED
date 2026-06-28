package com.mycompany.proyectofinal_ed;

public class ColaPacientes extends Cola {

    public ColaPacientes() {
        super();
    }

    // Inserta un paciente al final de la cola reutilizando frente y fin de la clase Cola.
    public void encolarPaciente(Paciente paciente) {
        NodoPaciente nuevo = new NodoPaciente(paciente);
        if (estaVacia()) {
            setFrente(nuevo);
        } else {
            getFin().setSiguiente(nuevo);
        }
        setFin(nuevo);
    }

    // Método que elimina un paciente de la cola
    public Paciente desencolarPaciente() throws Exception {
        if (this.estaVacia()){   // Devuelve que la cola está vacía.
            throw new Exception("La Cola está vacía");
        }
        // De acá en adelante la cola tiene elementos.
        Paciente aux = ((NodoPaciente) getFrente()).getPaciente();   // Guardar el paciente que tiene el frente antes de eliminarlo.
        setFrente(getFrente().getSiguiente());     // Mueve la referencia de Frente al siguiente nodo (Elimina el primero).
        if (estaVacia())                 // Si la cola queda nula después de eliminar.
            setFin(null);                     // hago nulo el fin.
        return aux;                         // Retorno el paciente que tenía el frente antes de eliminarlo.
    }
}
