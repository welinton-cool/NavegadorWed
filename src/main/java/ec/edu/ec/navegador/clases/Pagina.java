
package ec.edu.ec.navegador.clases;

import java.util.Stack;



public class Pagina {
    private String actual;
    private Stack <String> atras;
    private Stack <String> adelante;

    public Pagina(String actual, Stack<String> atras, Stack<String> adelante) {
        this.actual = actual;
        this.atras = atras;
        this.adelante = adelante;
    }
    public boolean navegarAdelante(){
        //Este medotodo a se pone en la pila actual 
        atras.push (actual);
        actual = adelante.peek();
        adelante.pop();
                
        return true;
    }
   // Método para ir hacia atrás en el historial
    public boolean navegarAtras() {
        if (atras.isEmpty()) {
            System.out.println("No hay páginas para retroceder.");
            return false;
        }
        adelante.push(actual);           // Guarda la página actual en el historial de adelante
        actual = atras.pop();            // Toma la última página del historial de atrás
        return true;
    }
              // Método para visitar una nueva página
    public void visitar(String nuevaPagina) {
        atras.push(actual);              // Guarda la página actual en el historial de atrás
        actual = nuevaPagina;            // Actualiza la página actual
        adelante.clear();                // Limpia el historial de adelante (ya no es válido)
    }
           // Mostrar información del estado actual
    public void mostrarEstado() {
        System.out.println("Página actual: " + actual);
        System.out.println("Historial atrás: " + atras);
        System.out.println("Historial adelante: " + adelante);
        System.out.println("-----------------------------");
    }
            
}
