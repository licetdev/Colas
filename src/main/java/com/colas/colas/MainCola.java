
package com.colas.colas;


public class MainCola {

    public static void main(String[] args) {
    
        Cola objCola = new Cola(); //
        
        System.out.println(" SIMULACIÓN DE ESTRUCTURA DE DATOS COLAS ");
        System.out.println(" ENCOLANDO DATOS'");
        objCola.encolar(40);
        objCola.encolar(11);
        objCola.encolar(70);
        objCola.encolar(5);
        System.out.println("\n MOSTRAR DATOS ENCOLADOS ");
        objCola.mostrar();
        
        System.out.println("\n DESENCOLANDO DATOS");
        objCola.desencolar();
        objCola.desencolar();
        
        System.out.println("\n DATOS RESTANTES EN LA COLA: ");
        objCola.mostrar();
        
    }
}
