package BTree;

public class Simulacion {
    public static void main(String[] args) {
        System.out.println("=== SIMULACIÓN DE EFICIENCIA: ÁRBOL B VS ÁRBOL B+ ===");
        
        realizarPrueba(5, 50000);   // Árbol muy alto
        realizarPrueba(100, 50000); // Árbol muy chato
    }

    public static void realizarPrueba(int grado, int N) {
        ArbolB arbolB = new ArbolB(grado);
        ArbolBPlus arbolBP = new ArbolBPlus(grado);

        // Llenar datos
        for(int i = 0; i < N; i++) {
            arbolB.insertar(i);
            arbolBP.insertar(i);
        }

        int startRange = 10000;
        int endRange = 20000;

        // Prueba Árbol B
        long t1 = System.nanoTime();
        int countB = arbolB.buscarRango(startRange, endRange).size();
        long t2 = System.nanoTime();

        // Prueba Árbol B+
        long t3 = System.nanoTime();
        int countBP = arbolBP.buscarRango(startRange, endRange).size();
        long t4 = System.nanoTime();

        System.out.println("\n[Configuracion: Grado=" + grado + ", Datos=" + N + "]");
        System.out.println("Arbol B  (Recursivo):  " + (t2 - t1) + " ns");
        System.out.println("Arbol B+ (Secuencial): " + (t4 - t3) + " ns");
        
        double x = (double)(t2-t1)/(t4-t3);
        System.out.printf(">>> Con grado %d, el B+ es %.2f veces más rápido.\n", grado, x);
    }
}