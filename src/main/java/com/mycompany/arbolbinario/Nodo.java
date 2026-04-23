
package com.mycompany.arbolbinario;
class Nodo { // Clase que representa un nodo del árbol
    int dato; // Guarda el valor del nodo
    Nodo izquierdo, derecho; // Referencias a los hijos

    Nodo(int valor) { // Constructor del nodo
        dato = valor; // Asigna el valor al nodo
        izquierdo = derecho = null; // Inicialmente no tiene hijos
    }
}