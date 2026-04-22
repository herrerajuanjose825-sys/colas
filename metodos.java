import java.util.Scanner;
import java.util.LinkedList;
import java.time.LocalTime;

public class metodos {

    public LinkedList<banco> llenado(LinkedList<banco>l, LinkedList<banco> aux ,Scanner sc){
        boolean pedir=true;
        while (pedir) {
    
        banco b= new banco();
        System.out.println("Ingrese el nombre del cliente ");
        sc.nextLine();
        b.setNombre(sc.nextLine());
        System.out.println("Ingrese la identificacion del cliente ");
        b.setId(sc.next());
        System.out.println("Ingrese el tipo de servicio que el cliente va a realizar ");
        b.setTipo_servicio(sc.next());
        b.setLlegada(LocalTime.now());
        b.setAtendido(false);
        l.addLast(b);
        banco c= new banco();
        c.setNombre(b.getNombre());
        c.setId(b.getId());
        c.setLlegada(b.getLlegada());
        aux.addLast(c);

            System.out.println("se agrego correctamente el cliente ");
            System.out.println("------------------------------------------------");
            System.out.println("desea continuar ingresando cliente  1) si  2) no ");
            int opt = sc.nextInt();
            if (opt==2){
                pedir=false;
            }
        }
    return l;
    }

    public static void mostrar(LinkedList<banco>l){

        for (banco b : l) {
            System.out.println("Nombre: " + b.getNombre());
            System.out.println("ID: " + b.getId());
            System.out.println("Hora: " + b.getLlegada());
            System.out.println("Servicio: " + b.getTipo_servicio());
            System.out.println("--------------------------------------");
            System.out.println();
        }
    }

    public LinkedList<banco> atender(LinkedList<banco>l, LinkedList<banco>atendidos){
        if(!l.isEmpty()){
            System.out.println("Se esta atendiendo al usuario");
            System.out.println("Nombre: "+l.getFirst().getNombre());
            System.out.println("ID:" + l.getFirst().getId());
            System.out.println("Servicio: "+ l.getFirst().getTipo_servicio());
            System.out.println("Hora de atencion: " + l.getFirst().getLlegada());
            l.getFirst().setAtendido(true);

            atendidos.addLast(l.getFirst());
            l.removeFirst();
        }

        else{
            System.out.println("La cola del banco esta vacia");
        }
        return l;
    }

    public LinkedList<banco> siguiente(LinkedList<banco>l){
        if(!l.isEmpty()){
            System.out.println(" El proximo cliente a atender es:");
            System.out.println("Nombre: " + l.getFirst().getNombre());
            System.out.println("ID: " + l.getFirst().getId());
        }
        return l;
    }

    public LinkedList<banco> pendiente(LinkedList<banco>l){
        boolean pendientes=false;
        for (banco b : l) {

        if(b.isAtendido()==false){
            pendientes=true;
            System.out.println("Nombre: " + b.getNombre());
            System.out.println("ID: " + b.getId());
            System.out.println("Hora: " + b.getLlegada());
            System.out.println("Servicio: " + b.getTipo_servicio());
            System.out.println("--------------------------------------");
            System.out.println();
        }}

        if(pendientes==false){
            System.out.println("Todos los clientes se atendieron");
        }
        
        return l;
    }


}

