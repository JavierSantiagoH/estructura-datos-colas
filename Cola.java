/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.colas;

/**
 * Francisco Javier Santiago Hernández 4:C
 */
public class Cola {
    private Nodo frente;   // el primero de la fila, al que le toca salir
    private Nodo fin;      // el ultimo de la fila, donde se forma el que llega
    private int tamanio;   // cuanta gente hay formada

    public Cola(){
        frente = null;
        fin = null;
        tamanio = 0;
    }

    //saca al primero de la fila y devuelve lo que traia
    public int dequeue(){
        if(estaVacia()){
            throw new IllegalStateException("La cola esta vacia, no hay a quien sacar");
        }
        int dato = frente.getDato();
        frente = frente.getSiguiente();  // el que seguia ahora es el primero
        if(frente == null){
            fin = null;                  // ya no quedo nadie, tambien se limpia el final
        }
        tamanio--;
        return dato;
    }

    //imprime la fila del frente hasta el final
    @Override
    public String toString(){
        if(estaVacia()){
            return "NULL";
        }
        String res = "";
        Nodo aux = frente;
        while(aux != null){
            res = res + "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }
        res = res + "NULL";
        return res;
    }

    //nomas dice cuantos hay en la fila
    public int getTamanio(){
        return tamanio;
    }

    //el que llega se forma hasta atras
    public void enqueue(int valor){
        Nodo nuevo = new Nodo(valor);
        if(estaVacia()){
            frente = nuevo;              // si no habia nadie, el nuevo es el primero
        }else{
            fin.setSiguiente(nuevo);     // el que iba al final ahora apunta al nuevo
        }
        fin = nuevo;                     // y el nuevo queda de ultimo
        tamanio++;
    }

    //ve quien va al frente pero sin sacarlo
    public int peek(){
        if(estaVacia()){
            throw new IllegalStateException("La cola esta vacia, no hay nadie al frente");
        }
        return frente.getDato();
    }

    //checa si la fila esta vacia
    public boolean estaVacia(){
        if(frente == null){
            return true;
        }
        return false;
    }
}
