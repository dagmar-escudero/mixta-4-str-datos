public class Main {
    public static void main(String[] args) {
        Listas listaConteo = new Listas();
        listaConteo.insertAtLast(7);
        listaConteo.insertAtLast(14);
        listaConteo.insertAtLast(21);
        listaConteo.insertAtLast(28);
        listaConteo.insertAtLast(35);
        System.out.print("Lista para contar: ");
        listaConteo.showList();
        System.out.println("Total de nodos: " + listaConteo.contar());

        Listas listaBusqueda = new Listas();
        listaBusqueda.insertAtStart(30);
        listaBusqueda.insertAtStart(20);
        listaBusqueda.insertAtStart(10);
        listaBusqueda.insertAtLast(40);
        System.out.print("Lista para buscar: ");
        listaBusqueda.showList();
        System.out.println("El 30 " + (listaBusqueda.buscar(30) ? "si esta" : "no esta") + ".");
        System.out.println("El 99 " + (listaBusqueda.buscar(99) ? "si esta" : "no esta") + ".");

        Listas listaMayor = new Listas();
        listaMayor.insertAtLast(25);
        listaMayor.insertAtLast(60);
        listaMayor.insertAtLast(15);
        listaMayor.insertAtLast(40);
        System.out.print("Lista para encontrar el mayor: ");
        listaMayor.showList();
        System.out.println("El dato mayor es: " + listaMayor.mayor());
    }
}