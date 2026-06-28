package com.mycompany.proyectofinal_ed;

public class Nodo {
    // Sección de Atributos.
   private int dato;    // Dato almacenado en el nodo.
   private Nodo siguiente;  // Referencia al siguiente nodo de la cola.

   // Sección de Constructores.

    public Nodo(int dato) {
        this.dato = dato;
    }

    public int getDato() {
        return dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }


}
