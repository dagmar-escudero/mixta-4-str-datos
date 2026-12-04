public class Main {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 1: Invertir numeros con la Pila ===");
        ejercicio1();

        System.out.println("=== Ejercicio 2: Invertir una palabra ===");
        ejercicio2();

        System.out.println("=== Ejercicio 3: Boton atras del navegador ===");
        ejercicio3();

        System.out.println("=== Ejercicio 4: Turnos en ventanilla ===");
        ejercicio4();

        System.out.println("=== Ejercicio 5: Cola de impresion ===");
        ejercicio5();
    }

    static void ejercicio1() {
        Pila pila = new Pila();
        pila.push(1); // 0
        pila.push(2); // 1
        pila.push(3); // 2
        pila.push(4); // 3

    System.out.print(pila.pop() + " "); //3
    System.out.print(pila.pop() + " "); // 2
    System.out.print(pila.pop() + " "); // 1
    System.out.print(pila.pop() + " "); // 0
       
        System.out.println();
    }

   static void ejercicio2() {
    PilaChar pila = new PilaChar();

    pila.push('J'); // 0
    pila.push('A'); // 1
    pila.push('V'); // 2
    pila.push('A'); // 3

    String resultado = "";

    resultado += pila.pop(); // 3 // A
    resultado += pila.pop(); // 2 // V
    resultado += pila.pop(); // 1 // A
    resultado += pila.pop(); // 0 // J

    System.out.println(resultado);
}

    static void ejercicio3() {
        PilaString pila = new PilaString();

        // Visitas 3 paginas
        pila.push("Inicio"); //0
        pila.push("Google"); // 1
        pila.push("YouTube"); //2 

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
        cola.enqueque("101"); //0
        cola.enqueque("102"); // 1
        cola.enqueque("103"); // 2 

        // Atienden al primero
        System.out.println("Se atendio el " + cola.dequeue()); // 0

        // Llega otro 104
        cola.enqueque("104"); // 3

        // Quien sigue y quien es el ultimo formado
        System.out.println("Sigue el " + cola.getfirst()); // 1
        System.out.println("el ultimo formado es el " + cola.peek()); // 104
    }

    static void ejercicio5() {
        Cola cola = new Cola();

        // Se mandan 3 trabajos a imprimir
        cola.enqueque("11");// 0
        cola.enqueque("12");// 1
        cola.enqueque("13");// 2

        // La impresora imprime 2
        System.out.println("Imprimiendo " + cola.dequeue()); // 0
        System.out.println("Imprimiendo " + cola.dequeue()); // 1

        // Cual sigue
        System.out.println("Sigue el " + cola.getfirst());
    }
}
