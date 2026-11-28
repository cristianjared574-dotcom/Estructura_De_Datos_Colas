/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Chris
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        cola pruebaCola = new cola();
        System.out.println("¿Está vacía? " + pruebaCola.isEmpty()+"\n "+"Tamaño: "+pruebaCola.getTamanio());

        pruebaCola.enqueue(10);
        pruebaCola.enqueue(20);
        pruebaCola.enqueue(30);
        System.out.println("Se ingresaron valores ordenadamente: 10, 20 y 30");
        System.out.println("¿Ahora esta vacia? " + pruebaCola.isEmpty());
        System.out.println("Tamaño: " + pruebaCola.getTamanio());

        System.out.println("El valor del frente es: " + pruebaCola.peek());

        System.out.println("hacemos la primer eliminacion de: " + pruebaCola.dequeue());

        System.out.println("Tamaño final: " + pruebaCola.getTamanio());
        System.out.println("Ahora el valor del frente es: " + pruebaCola.peek());
    }
    
}
