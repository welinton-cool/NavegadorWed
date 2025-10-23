

package ec.edu.ec.navegador;

import ec.edu.ec.navegador.clases.Pagina;
import java.util.Stack;


public class Navegador {

    public static void main(String[] args) {
    
    Stack<String> atras = new Stack<>();
    Stack<String> adelante = new Stack<>();
    Pagina nav = new Pagina("inicio.com", atras, adelante);

    nav.visitar("pagina1.com");
    nav.visitar("pagina2.com");
    nav.visitar("pagina3.com");
    nav.mostrarEstado();

    nav.navegarAtras();
    nav.mostrarEstado();

    nav.navegarAdelante();
    nav.mostrarEstado();
}

    }

