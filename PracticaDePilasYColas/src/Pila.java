public class Pila {
    private int[] datos;
    private int tope;

    public Pila(int capacidad) {
        datos = new int[capacidad];
        tope = -1;
    }

    public Pila() {
        this(10);
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public void push(int valor) {
        if (estaLlena()) {
            System.out.println("La pila esta llena");
            return;
        }
        tope++;
        datos[tope] = valor;
    }

    public int pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return -1;
        }
        int valor = datos[tope];
        tope--;
        return valor;
    }

    public int peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return -1;
        }
        return datos[tope];
    }
}
