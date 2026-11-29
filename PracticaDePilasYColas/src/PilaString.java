public class PilaString {
    private String[] datos;
    private int tope;

    public PilaString(int capacidad) {
        datos = new String[capacidad];
        tope = -1;
    }

    public PilaString() {
        this(10);
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    public void push(String valor) {
        if (estaLlena()) {
            System.out.println("La pila esta llena");
            return;
        }
        tope++;
        datos[tope] = valor;
    }

    public String pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        String valor = datos[tope];
        tope--;
        return valor;
    }

    public String peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        return datos[tope];
    }
}
