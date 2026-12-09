/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.colas;

/**
 * Nodo que usa la cola, es como cada persona en la fila
 * Francisco Javier Santiago Hernández 4:C
 */
public class Nodo {
    //Lo que lleva cada nodo
    int dato;          // el numero que guarda
    Nodo siguiente;    // el de atras en la fila (null si es el ultimo)

    //Constructor cuando nomas llega el dato y atras de el no hay nadie
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    //Constructor cuando ya sabemos quien va detras
    public Nodo(int dato, Nodo siguiente){
        this.dato = dato;
        this.siguiente = siguiente;
    }

    //Getters y setters
    public void setDato(int dato){
        this.dato = dato;
    }

    public int getDato(){
        return dato;
    }

    public void setSiguiente(Nodo siguiente){
        this.siguiente = siguiente;
    }

    public Nodo getSiguiente(){
        return siguiente;
    }
}
