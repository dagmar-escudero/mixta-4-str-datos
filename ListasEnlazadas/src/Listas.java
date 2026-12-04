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

        while (aux != null) {           // SI HAY NODO ES DIFERENTE DE NULL ENTONCES ES TRUE, PERO SI ES NULL ENTONCES ES FALSE Y TERMINA       
            System.out.print(aux.data); // MIENTRAS HAYA NODO, IMPRIME EL DATO DEL NODO
            if (aux.next != null) {     // SI HAY UN SIGUIENTE NODO, IMPRIME UN ESPACIO 
                System.out.print(" ");
            }
            aux = aux.next;     // AVANZA AL SIGUIENTE NODO
        }
        System.out.println(); // IMPRIME UN SALTO DE LINEA AL FINAL DE LA LISTA SOLO PARA ESTETICA
    }

    public void insertAtLast(int data) {
        Node newNode = new Node(data); // CREA UN NUEVO NODO CON EL DATO DADO

        if (head == null) {    // SI LA LISTA ESTA VACIA, EL NUEVO NODO SE CONVIERTE EN LA CABEZA DE LA LISTA
            head = newNode;    // SE AGREGA EL NUEVO NODO COMO CABEZA DE LA LISTA
        } else {
            Node aux = head;   // GUARDA LA CABEZA DE LA LISTA EN UNA VARIABLE AUXILIAR PARA RECORRER LA LISTA

            while (aux.next != null) {  //BUSCA EL ULTIMO NODO DE LA LISTA
                aux = aux.next;    // SE QUEDA CON EL ULTIMO NODO EL QUE APUNTA A NULL 
            }

            aux.next = newNode; //EL ULTIMO QUE APUNTABA ANULL AHORA SU NEXT ES EL NUEVO NODO 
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
        Node aux = this.head;        // guarda la cabeza de la lista 

        while (aux != null) {           // PREGUNTA SI HAY OTRO NODO 
            if (aux.data == dato) {     // COMPARA SI EL DATO DEL NODO ES IGUAL AL DATO QUE SE BUSCA
                return true;            // SI ES IGUAL, RETORNA TRUE Y TERMINA EL METODO
            }
            aux = aux.next;            // SI NO ES IGUAL, AVANZA AL SIGUIENTE NODO Y REPITE EL PROCESO HASTA QUE NO HAYA MAS NODOS
        }

        return false;   // SI NO SE ENCUENTRA EL DATO, RETORNA FALSE Y ESO DICE QUE NO SE ENCONTRO EL DATO
    }

    public int mayor() {
        if (this.head == null) {
            System.out.println("Error: La lista esta vacia.");
            return 0;
        } else {
            int mayor = this.head.data; // GUARDA EL DATO DEL PRIMER NODO COMO EL MAYOR INICIALMENTE
            Node aux = this.head.next; // COMIENZA A RECORRER LA LISTA DESDE EL SEGUNDO NODO

            while (aux != null) {       // MIENTRAS HAYA NODOS EN LA LISTA
                if (aux.data > mayor) { // COMPARA EL DATO DEL NODO ACTUAL CON EL MAYOR ENCONTRADO HASTA AHORA
                    mayor = aux.data;   // SI EL DATO ACTUAL ES MAYOR, ACTUALIZA EL MAYOR
                }
                aux = aux.next;       // AVANZA AL SIGUIENTE NODO RECORRE LA LISTA
            }

            return mayor;     // RETORNA EL MAYOR DATO ENCONTRADO EN LA LISTA
        }
    }
}
