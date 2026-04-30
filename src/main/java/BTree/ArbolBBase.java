
package BTree;

// Archivo: ArbolBBase.java, autor = eesteban
import java.util.List;

public abstract class ArbolBBase {
    protected int T; // Grado mínimo del árbol
    public abstract void insertar(int llave);
    public abstract List<Integer> buscarRango(int inicio, int fin);
}