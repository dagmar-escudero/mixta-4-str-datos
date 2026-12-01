public class Cola {
    String [] datos = new String[5];
    int inicio;
    int fin;


    public Cola (){
        this.inicio=0;
        this.fin=-1;
    }


    public void enqueque(String dato) {
        if (fin==4){


            System.out.println("El rechazo de: "+dato);
            return;
        }


        fin+=1;
        datos[fin]=dato;
    }
    public String peek(){
        return datos[fin];


    }
    public String getfirst(){
        return datos[inicio];


    }
    public String dequeue(){
        String valor=datos[inicio];
        inicio+=1;
        return valor;
    }
    public boolean isEmpty(){
        return  fin< inicio;//Solo daria true, cuando inicio sea -1
    }
    public boolean isFull(){
        return fin==4;
    }



}