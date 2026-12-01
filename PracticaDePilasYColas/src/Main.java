public class Main {

    public static void main(String[] args) {
        System.out.println("--- Ejercicio 1: Invertir numeros con la Pila ---");
        ejercicio1();

        System.out.println("--- Ejercicio 2: Invertir una palabra ---");
        ejercicio2();

        System.out.println("--- Ejercicio 3: Boton atras del navegador ---");
        ejercicio3();

        System.out.println("--- Ejercicio 4: Turnos en ventanilla ---");
        ejercicio4();

        System.out.println("--- Ejercicio 5: Cola de impresion ---");
        ejercicio5();
    }

    static void ejercicio1() {
        Pila pila = new Pila();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);
        while (!pila.isEmpty()) {
            System.out.print(pila.pop() + " ");
        }
        System.out.println();
    }

    static void ejercicio2() {
        PilaChar pila = new PilaChar();
        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        String resultado = "";
        while (!pila.isEmpty()) {
            resultado += pila.pop();
        }
        System.out.println(resultado);
    }

    static void ejercicio3() {
        PilaString pila = new PilaString();

        // Visitas 3 paginas
        pila.push("Inicio");
        pila.push("Google");
        pila.push("YouTube");

        // Primer "atras"
        System.out.println("Salio " + pila.pop());
        System.out.println("Quedaste en " + pila.peek());

        // Segundo "atras"
        System.out.println("Salio " + pila.pop());
        System.out.println("Quedaste en " + pila.peek());
    }

    static void ejercicio4() {
        Cola cola = new Cola();

        // Llegan 3 personas con los turnos 101, 102 y 103,
        cola.enqueque("101");
        cola.enqueque("102");
        cola.enqueque("103");

        // Atienden al primero
        System.out.println("Se atendio el " + cola.dequeue());

        // Llega otro 104
        cola.enqueque("104");

        // Quien sigue y quien es el ultimo formado
        System.out.println("Sigue el " + cola.getfirst());
        System.out.println("el ultimo formado es el " + cola.peek());
    }

    static void ejercicio5() {
        Cola cola = new Cola();

        // Se mandan 3 trabajos a imprimir
        cola.enqueque("11");
        cola.enqueque("12");
        cola.enqueque("13");

        // La impresora imprime 2
        System.out.println("Imprimiendo " + cola.dequeue());
        System.out.println("Imprimiendo " + cola.dequeue());

        // Cual sigue
        System.out.println("Sigue el " + cola.getfirst());
    }
}