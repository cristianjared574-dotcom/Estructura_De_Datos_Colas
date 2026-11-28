/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chris
 */
public class nodo {
    //atributos
    private int dato;
    private nodo siguiente;
    
    //constructor
    public nodo(int _dato){
        dato = _dato;
        siguiente = null;
    }
    
    //get y set de dato
    public int getDato(){
        return dato;
    }
    
    public void setDato(int dato){
        this.dato = dato;
    }
    
    //get y set del enlace siguiente
    public nodo getSiguiente(){
        return siguiente;
    }
    public void setSiguiente(nodo sig){
        siguiente = sig;
    }
    
    
}
