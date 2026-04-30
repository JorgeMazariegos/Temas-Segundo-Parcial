package HilosProcesosConcurrencia;

import java.util.Random;

/**
 *
 * @author Jorge Mazariegos
 */
public class HilosJoin {
    public static void imprimirMensaje(String mensaje){
        try{
            Random rm = new Random();
            for(int i = 0 ; i < 5; i++){
                System.out.println(mensaje);
                
                int ms = (rm.nextInt(3)+1)*1000;
                Thread.sleep(ms);
            }
        }catch(InterruptedException e){
            System.out.println("Hilo interrumpido");
        }
    }
       
    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> imprimirMensaje("Mensaje del hilo 1"));
        Thread hilo2 = new Thread(() -> imprimirMensaje("Mensaje del hilo 2"));
        
        hilo1.start();
        hilo2.start();
        
        try{
            hilo1.join();
            hilo2.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Proceso Finalizado");
    }
}
