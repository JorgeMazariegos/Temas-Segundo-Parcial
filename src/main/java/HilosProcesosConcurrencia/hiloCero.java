/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HilosProcesosConcurrencia;

/**
 *
 * @author Jorge Mazariegos
 */
public class hiloCero {
    public static void dividirPorCero( ){
        try{
            int numero;
            numero = 1 /0;
        }catch(ArithmeticException e){
            System.out.println("Error en el hilo: " + e.getMessage());
        }

        
    }
       
    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> dividirPorCero());
        
        hilo1.start();
        
        try{
            hilo1.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
