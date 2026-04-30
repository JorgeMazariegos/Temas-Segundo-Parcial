/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HilosProcesosConcurrencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Jorge Mazariegos
 */
public class DescargaHilos {
    public static void descargarArchivo(String nombre){
        Random rm = new Random();
        int progreso = 0;
        
        try{
            while(progreso < 100){
                progreso += rm.nextInt(11)+5;
                if(100 < progreso){
                    progreso =100;
                }
                System.out.println(nombre + " Progreso: " + progreso + "%");
                Thread.sleep(rm.nextInt(400)+100);
            }
            System.out.println("Descarga finalizada del " + nombre);
        }catch(InterruptedException e){
            System.err.println("El hilo fue interrumpido");
        }
    }
    
    public static void main(String[] args){
        int numArchivos = 3;
        List<Thread> hilos = new ArrayList<>();
        for(int i = 0; i < numArchivos; i++){
            String nombreArchivo = "Archivo " + (i+1);
            Thread hilo = new Thread(() -> descargarArchivo(nombreArchivo));
            hilos.add(hilo);
            hilo.start();
        }
        
        for(Thread hilo : hilos){
            try{
                hilo.join();
            }catch(InterruptedException e){
                System.out.println("Hilo interrumpido");
            }
        }
        System.out.println("Descargas terminadas");
    }
}