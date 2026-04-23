
package com.mycompany.arbolbinario;

public class ArbolBinario { //Clase principal

    public static void main(String[] args) {

        // raíz
        Nodo raiz = new Nodo(10); // nodo principal del árbol

        // nivel 1
        raiz.izquierdo = new Nodo(5); // hijo izquierdo de la raíz
        raiz.derecho = new Nodo(15); // hijo derecho de la raíz

        // nivel 2
        raiz.derecho.izquierdo = new Nodo(12); // hijo izquierdo del nodo 15
        raiz.derecho.derecho = new Nodo(20); // hijo derecho del nodo 15

        // imprime la raíz
        System.out.println("Raíz: " + raiz.dato);

        // imprime nivel 1
        System.out.println("Hijo izquierdo: " + raiz.izquierdo.dato);
        System.out.println("Hijo derecho: " + raiz.derecho.dato);

        // imprime nivel 2
        System.out.println("Izquierdo del derecho: " + raiz.derecho.izquierdo.dato);
        System.out.println("Derecho del derecho: " + raiz.derecho.derecho.dato);
    }
}