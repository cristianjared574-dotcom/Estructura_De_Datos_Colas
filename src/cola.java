/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chris
 */
public class cola {
    private nodo frente;//es el primer elemento y es el punto de salida
    private nodo final_; //es el ultimo elemento agregado y es el punto de entrada para los nuevos elementos
    private int tamanio;
    
    public cola(){
        frente = null;
        final_ = null;
        tamanio = 0;
    }
    
    /*verificacion si la cola esta vacia*/
    public boolean isEmpty(){
        boolean respuesta = (frente == null)? true:false;
        return respuesta;
    }
    //saber el tamaño de la cola
    public int getTamanio(){
        return tamanio;
    }
    
    /*agrega un nuevo elemento al final de la cola*/
    public void enqueue(int dato){
        nodo nuevo = new nodo(dato);
        if(isEmpty()){
            frente = nuevo;
        }else{
            final_.setSiguiente(nuevo);
        }
        final_ = nuevo;
        tamanio++;
    }
    
    /*aqui retira el nodo del frente (es decir, "frente") y devuelve el valor, pero tambien el nodo siguiente pasa a ser "frente"*/
    public int dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("La cola esta vacia");
        }
        
        int valor = frente.getDato();
        frente = frente.getSiguiente();//el segundo elemento pasa a ser el nuevo frente
        
        if(frente == null){
            final_ = null; //la cola queda vacia, se limpia igual el final
        }
        tamanio--;
        return valor;
    }
    
    /*este metodo devuelve el valor del frente */
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }
    
    
}
