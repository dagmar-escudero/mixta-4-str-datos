public class Pila {
    int [] datos = new int[5];
    int tope;

    public Pila() {
        tope = -1;
    }

    public void push(int dato) {
        if (tope == 4) {
            System.out.println("No se puede ya se lleno la pila");
            return;
        }
        this.tope += 1;  // Incrementa el tope antes de asignar el valor POSICION -1 +1 = 0
        this.datos[tope] = dato; // Asigna el valor al índice correcto
    }

    public int peek() {    // Devuelve el valor en la cima de la pila sin eliminarlo
        return datos[tope];
    }

    public int pop() {            // Devuelve el valor en la cima de la pila y lo elimina
        int valor = datos[tope];
        tope = tope - 1;
        return valor;
    }

}
