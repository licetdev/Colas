
package com.colas.colas;


public class Cola {
    private Nodo frente;
    private Nodo ultimo;
    private int tamaño;

    public Cola() {
        this.frente = null;
        this.tamaño = 0;
    }

    public boolean encolar(int dato){
        Nodo nuevo = new Nodo(dato);
        boolean respuesta = false;
        if (isEmpty()) {
            frente = nuevo;
            ultimo = nuevo;
            respuesta = true;
            return respuesta;
        } 
        else {
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
            respuesta = true;
            return respuesta;
        }
    }

    public boolean desencolar(){
        boolean respuesta = false;
        if (isEmpty()){
            return respuesta;
        } 
        else {
            frente = frente.getSiguiente();
            return respuesta;
        }
    }

    public boolean isEmpty(){
        return frente == null;
    }

    public boolean isFull(){
        return false;
    }

    public int peek(){
        return 0;
    }

    public void mostrar(){
        Nodo actual = frente;
        while (actual != null) {
            System.out.print(actual.getDato() + " ");
            actual = actual.getSiguiente();
        }
        System.out.println();
    }
}
