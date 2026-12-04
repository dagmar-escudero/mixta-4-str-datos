dagmar
dagmar3053
En una llamada
﻿
Maxo
 ha aceptado tu solicitud de amistad. — 28/11/2026 20:00
Maxo
 ha iniciado una llamada que ha durado una hora. — 28/11/2026 20:00
Maxo
 ha iniciado una llamada que ha durado 4 horas. — 1/12/2026 08:16
Maxo — 1/12/2026 08:17
https://github.com/20253ds114-design/mixta-4-str-datos/tree/main/CustomQueue/src
GitHub
mixta-4-str-datos/CustomQueue/src at main · 20253ds114-design/mixt...
Contribute to 20253ds114-design/mixta-4-str-datos development by creating an account on GitHub.
mixta-4-str-datos/CustomQueue/src at main · 20253ds114-design/mixt...
Maxo — 1/12/2026 08:51
https://github.com/AngelAvila2025/mixta-4-str-datos/tree/main/PracticaDePilasYColas
GitHub
mixta-4-str-datos/PracticaDePilasYColas at main · AngelAvila2025/m...
Contribute to AngelAvila2025/mixta-4-str-datos development by creating an account on GitHub.
mixta-4-str-datos/PracticaDePilasYColas at main · AngelAvila2025/m...
Maxo
 ha iniciado una llamada que ha durado 3 horas. — 2/12/2026 15:03
Maxo — 2/12/2026 17:40
public class ListaSimple {
    public Node head;

    public ListaSimple() {
        head = null;
    }

    public void insertAtStart(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        this.head = newNode;
    }

    public void showList() {
        Node aux = this.head;

        while (aux != null) {
            System.out.print(aux.data);
            if (aux.next != null) {
                System.out.print(" ");
            }
            aux = aux.next;
        }
        System.out.println();
    }

    public void insertAtLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node aux = head;

            while (aux.next != null) {
                aux = aux.next;
            }

            aux.next = newNode;
        }
    }

    public int contar() {
        int cantidad = 0;
        Node aux = this.head;

        while (aux != null) {
            cantidad++;
            aux = aux.next;
        }

        return cantidad;
    }

    public boolean buscar(int dato) {
        Node aux = this.head;

        while (aux != null) {
            if (aux.data == dato) {
                return true;
            }
            aux = aux.next;
        }

        return false;
    }

public int mayor() {
    if (this.head == null) {
        System.out.println("Error: La lista esta vacia.");
        return 0;
    } else {
        int mayor = this.head.data;
        Node aux = this.head.next;

        while (aux != null) {
            if (aux.data > mayor) {
                mayor = aux.data;
            }
            aux = aux.next;
        }

        return mayor;
    }
}
}
Tienes una llamada perdida de 
Maxo
 que ha durado unos segundos. — ayer a las 14:29
Maxo
 ha iniciado una llamada. — 12:01
Maxo — 13:45
Imagen
Maxo — 14:10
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
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);

    System.out.print(pila.pop() + " ");
    System.out.print(pila.pop() + " ");
    System.out.print(pila.pop() + " ");
    System.out.print(pila.pop() + " ");
       
        System.out.println();
    }

   static void ejercicio2() {
    PilaChar pila = new PilaChar();

    pila.push('J');
    pila.push('A');
    pila.push('V');
    pila.push('A');

    String resultado = "";

    resultado += pila.pop();
    resultado += pila.pop();
    resultado += pila.pop();
    resultado += pila.pop();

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
        cola.enqueque("11");// 0
        cola.enqueque("12");// 1
        cola.enqueque("13");// 2

        // La impresora imprime 2
        System.out.println("Imprimiendo " + cola.dequeue()); // 0
        System.out.println("Imprimiendo " + cola.dequeue()); // 1

... (4 líneas restantes)

message.txt
3 KB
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
Maxo — 14:36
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

... (4 líneas restantes)

message.txt
3 KB
﻿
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
