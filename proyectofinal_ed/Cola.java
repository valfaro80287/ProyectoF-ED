
package com.mycompany.proyectofinal_ed;

public class Cola {
    // Sección de Atributos.
    private Nodo frente;    // Apunta al primer elemento de la cola.
    private Nodo fin;       // Apunta al último elemento de la cola.

    // Sección de Get y Set

    public void setFrente(Nodo frente) {
        this.frente = frente;
    }

    public void setFin(Nodo fin) {
        this.fin = fin;
    }

    public Nodo getFrente() {
        return frente;
    }

    public Nodo getFin() {
        return fin;
    }


    // Sección de Constructores.

    public Cola() {
        this.frente = this.fin = null; // Inicializo la cola vacía.
    }

    // Seccióm de Operaciones de la cola.

    // Método que inserta un elemento a la cola (enqueue)
    public void encolar(int dato){

       Nodo nuevo = new Nodo(dato);     // Crear un nuevo nodo con el dato (Crear una nueva cajita.)
       if (this.estaVacia()){    // Si la cola está vacía.
           this.frente = nuevo;
       }else{ // Si la cola ya tiene elementos.
           // Amarro el nuevo elemento a la cola.
           fin.setSiguiente(nuevo);
       }
       // Muevo el último para que sea este nuevo elemento.
       this.fin = nuevo;
    }


    // Método que elimina un elemento de la cola (dequeue)
    public int desencolar()throws Exception {
        if (this.estaVacia()){   // Signifca que la cola está vacía.
            throw new Exception("La Cola está vacía");
        }

       // De acá en adelante se que la cola tiene elementos.
        int aux = frente.getDato();         // Guardar el valor que tiene el frente antes de eliminarlo.
        this.frente = frente.getSiguiente();     // Mueve la referencia de Frente al siguiente nodo (Elimina el primero).

        if (estaVacia())                 // Si la cola queda nula después de eliminar.
            fin = null;                     // hago nulo el fin.

        return aux;                         // Retorno el valor que tenía frente de eliminarlo.
    }

    // Método que elimina un elemento de la cola (dequeue)
    public int desencolar2()throws Exception {
        if (estaVacia()){   // Signifca que la cola está vacía.
            throw new Exception("La Cola está vacía");
        }
        int aux = frente.getDato();         // Guardar el valor que tiene el frente antes de eliminarlo.
        if (frente == fin) // La cola solo tiene un elemento.  (Comparo el nodo COMPLETO).
            frente = fin = null;
        else            // La cola tiene mas de un elemento.
            frente = frente.getSiguiente();
        return aux;                         // Retorno el valor que tenía frente de eliminarlo.
    }

    // Verifica si la cola está vacía.
    public boolean estaVacia(){
        return frente == null;  // Devolver true si no hay elemento.
        /*if (frente == null)
             return true;
        else
            return false;*/

    }

    public void imprimeCola(){
        Nodo aux = frente; // Creo una variable auxiliar y la igualo a la cima. Esta variable me permitirá
                         // recorrer la EEDD sin alterarla. Para no mover la cima.
        while (aux != null){
            System.out.println(aux.getDato());
            aux = aux.getSiguiente();
        }
    }


}
