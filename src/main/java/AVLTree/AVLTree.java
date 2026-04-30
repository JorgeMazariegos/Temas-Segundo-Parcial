/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AVLTree;

/**
 *
 * @author AMD 5600G
 */
public class AVLTree {
    Nodo raiz = null;
    
    static Nodo insertar(Nodo nodo, int valor){
        if(nodo == null){
            return new Nodo(valor);
        }
        
        if(valor < nodo.valor){
            nodo.izquierdo = insertar(nodo.izquierdo, valor);
        }else if(valor > nodo.valor){
            nodo.derecho = insertar(nodo.derecho, valor);
        }else{
            return nodo;
        } 
        
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        
        int factorEquilibrio = getFactorEquilibrio(nodo);
        
        // Rotación derecha
        if(factorEquilibrio > 1 && valor < nodo.izquierdo.valor){
            return rotacionDerecha(nodo);
        }
        
        //Rotación izquierda
        if(factorEquilibrio <  -1 && valor > nodo.derecho.valor){
            return rotacionIzquierda(nodo);
        }
        
        //Rotación izquierda derecha
        if(factorEquilibrio > 1 && valor > nodo.izquierdo.valor){
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }
        
        //Rotación derecha izquierda
        if(factorEquilibrio < -1 && valor < nodo.derecho.valor){
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }
        
        return nodo;
    }
     
    static Nodo eliminarNodo(Nodo raiz, int valor){
        if(raiz == null){
            return raiz;
        }
        if(valor < raiz.getValor() ){
            raiz.izquierdo = eliminarNodo(raiz.izquierdo, valor);
        }else if(valor > raiz.getValor()){
            raiz.derecho = eliminarNodo(raiz.derecho, valor);
        } else {
            if(raiz.izquierdo == null || raiz.derecho == null){
                Nodo temporal = raiz.izquierdo!=null ? raiz.izquierdo : raiz.derecho;
                
                if(temporal == null){
                    temporal = raiz;
                    raiz = null;
                }else{
                    return temporal;
                }
                
            }else{
                Nodo temporal = nodoValorMinimo(raiz.derecho);
                raiz.setValor(temporal.getValor());
                raiz.derecho = eliminarNodo(raiz.derecho, temporal.getValor());
            }
        }
        if(raiz == null){
            return raiz;
        }
        
        raiz.altura = 1 + Math.max(altura(raiz.izquierdo), altura(raiz.derecho));
        
        int factorEquilibrio = getFactorEquilibrio(raiz);
        
        // Rotación derecha
        if(factorEquilibrio > 1 && valor < raiz.izquierdo.valor){
            return rotacionDerecha(raiz);
        }
        
        //Rotación izquierda
        if(factorEquilibrio <  -1 && valor > raiz.derecho.valor){
            return rotacionIzquierda(raiz);
        }
        
        //Rotación izquierda derecha
        if(factorEquilibrio > 1 && valor > raiz.izquierdo.valor){
            raiz.izquierdo = rotacionIzquierda(raiz.izquierdo);
            return rotacionDerecha(raiz);
        }
        
        //Rotación derecha izquierda
        if(factorEquilibrio < -1 && valor < raiz.derecho.valor){
            raiz.derecho = rotacionDerecha(raiz.derecho);
            return rotacionIzquierda(raiz);
        }
        return raiz;
    }
    
    static Nodo rotacionDerecha(Nodo y) { 
        Nodo x = y.izquierdo;
        Nodo z = x.derecho;
        
        x.derecho = y;
        y.izquierdo = z;
        
        y.altura = 1 + Math.max(altura(y.izquierdo), altura(y.derecho));
        x.altura = 1 + Math.max(altura(x.izquierdo), altura(x.derecho));
        
        return x; 
    } 
    
    static Nodo rotacionIzquierda(Nodo x){
        Nodo y = x.derecho;
        Nodo z = y.izquierdo;
        
        y.izquierdo = x;
        x.derecho = z;
        
        x.altura = 1 + Math.max(altura(y.izquierdo), altura(y.derecho));
        y.altura = 1 + Math.max(altura(x.izquierdo), altura(x.derecho));
        
        return y;
    }
    
    static void preOrden(Nodo raiz) { 
        if (raiz != null) { 
            System.out.print(raiz.valor + " "); 
            preOrden(raiz.izquierdo); 
            preOrden(raiz.derecho); 
        } 
    }
    
    static void inOrden(Nodo raiz) { 
        if (raiz != null) {            
            inOrden(raiz.izquierdo);
            System.out.print(raiz.valor + " "); 
            inOrden(raiz.derecho); 
        } 
    }
    
    static void postOrden(Nodo raiz){
        if (raiz != null) {            
            postOrden(raiz.izquierdo);             
            postOrden(raiz.derecho); 
            System.out.print(raiz.valor + " ");
        } 
    }
    
    static Nodo nodoValorMinimo(Nodo nodo){
        Nodo actual = nodo;
        
        while(actual.izquierdo != null){
            actual = actual.izquierdo;
        }
        return actual;
    }
    
    static int getFactorEquilibrio(Nodo n){
        if(n == null){
            return 0;
        }
        return altura(n.izquierdo) - altura(n.derecho);
    }
    
    static int altura(Nodo n){
        if(n == null){
            return 0;
        }
        return n.altura;
    }
    
    public static void main(String[] args) { 

    }
}
