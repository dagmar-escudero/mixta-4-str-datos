public class PilaChar {
    private char[] datos;
    private int tope;

    public PilaChar(int capacidad) {
        datos = new char[capacidad];
        tope = -1;
    }

    public PilaChar() {
        this(10);
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public void push(char valor) {
        if (estaLlena()) {
            System.out.println("La pila esta llena");
            return;
        }
        tope++;
        datos[tope] = valor;
    }

    public char pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return '\0';
        }
        char valor = datos[tope];
        tope--;
        return valor;
    }

    public char peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return '\0';
        }
        return datos[tope];
    }
}
