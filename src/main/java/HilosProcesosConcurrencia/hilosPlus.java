/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HilosProcesosConcurrencia;

import java.util.Random;

/**
 *
 * @author Jorge Mazariegos
 */
public class hilosPlus {
    static int variable = 0;
    public static void sumarDiezMil( ){
        try{
            for(int i = 0 ; i < 10000; i++){
               
                variable += 1;
                Thread.sleep(1);
            }
        }catch(InterruptedException e){
            System.out.println("Hilo interrumpido");
        }
    }
       
    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> sumarDiezMil());
        Thread hilo2 = new Thread(() -> sumarDiezMil());
        
        hilo1.start();
        hilo2.start();
        
        try{
            hilo1.join();
            hilo2.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Hilos terminados! total: " + variable);
    }
}
