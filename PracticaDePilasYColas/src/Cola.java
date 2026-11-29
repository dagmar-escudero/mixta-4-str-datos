public class Cola {
    private int[] datos;
    private int frente;
    private int fin;
    private int tamanio;

    public Cola(int capacidad) {
        datos = new int[capacidad];
        frente = 0;
        fin = -1;
        tamanio = 0;
    }

    public Cola() {
        this(10);
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public boolean estaLlena() {
        return tamanio == datos.length;
    }

    public void enqueue(int valor) {
        if (estaLlena()) {
            System.out.println("La cola esta llena");
            return;
        }
        fin = (fin + 1) % datos.length;
        datos[fin] = valor;
        tamanio++;
    }

    public int dequeue() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia");
            return -1;
        }
        int valor = datos[frente];
        frente = (frente + 1) % datos.length;
        tamanio--;
        return valor;
    }

    public int peek() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia");
            return -1;
        }
        return datos[frente];
    }
}
