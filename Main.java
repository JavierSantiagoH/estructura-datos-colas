/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.colas;

/**
 * Pruebas de la cola
 * Francisco Javier Santiago Hernández 4:C
 */
public class Main {
    public static void main(String[] args) {
        Cola fila = new Cola();

        System.out.println("=== 1. Fila recien creada, no hay nadie ===");
        System.out.println(fila + "  estaVacia: " + fila.estaVacia() + ", tamanio: " + fila.getTamanio());

        System.out.println("\n=== 2. Llegan 5, 15, 25 y 35 (en ese orden) ===");
        fila.enqueue(5);
        fila.enqueue(15);
        fila.enqueue(25);
        fila.enqueue(35);
        System.out.println(fila);                          // [5]->[15]->[25]->[35]->NULL
        System.out.println("tamanio: " + fila.getTamanio()); // 4

        System.out.println("\n=== 3. peek: a ver quien va al frente ===");
        System.out.println("peek: " + fila.peek());        // 5
        System.out.println(fila);                          // igualito: [5]->[15]->[25]->[35]->NULL

        System.out.println("\n=== 4. dequeue: sale el primero que llego ===");
        System.out.println("dequeue: " + fila.dequeue());  // 5
        System.out.println(fila);                          // [15]->[25]->[35]->NULL

        System.out.println("\n=== 5. Llega el 60 y atienden a otro ===");
        fila.enqueue(60);
        System.out.println(fila);                          // [15]->[25]->[35]->[60]->NULL
        System.out.println("dequeue: " + fila.dequeue());  // 15
        System.out.println(fila);                          // [25]->[35]->[60]->NULL

        System.out.println("\n=== 6. Se atiende a todos hasta vaciar la fila ===");
        System.out.println("dequeue: " + fila.dequeue());  // 25
        System.out.println("dequeue: " + fila.dequeue());  // 35
        System.out.println("dequeue: " + fila.dequeue());  // 60
        System.out.println(fila);                          // NULL
        System.out.println("estaVacia: " + fila.estaVacia() + ", tamanio: " + fila.getTamanio());

        System.out.println("\n=== 7. dequeue con la fila vacia ===");
        try {
            fila.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Excepcion esperada: " + e.getMessage());
        }

        System.out.println("\n=== 8. peek con la fila vacia ===");
        try {
            fila.peek();
        } catch (IllegalStateException e) {
            System.out.println("Excepcion esperada: " + e.getMessage());
        }

        System.out.println("\n=== 9. Ya vacia, llega alguien nuevo (el 99) ===");
        fila.enqueue(99);
        System.out.println(fila);                          // [99]->NULL
        System.out.println("peek: " + fila.peek());        // 99
        System.out.println("tamanio: " + fila.getTamanio()); // 1
    }
}
