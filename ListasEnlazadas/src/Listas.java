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
