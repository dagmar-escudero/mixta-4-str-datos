public class Cola {
    String [] datos = new String[5];
    int inicio;
    int fin;


    public Cola (){    
        this.inicio=0;
        this.fin=-1;  
    }


    public void enqueque(String dato) {  //LO MISMO QUE PUSH 
        if (fin==4){
            System.out.println("La cola esta llena: "+dato);
            return;
        }
        fin = fin + 1;    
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
        inicio = inicio + 1;
        return valor;
    }

}
