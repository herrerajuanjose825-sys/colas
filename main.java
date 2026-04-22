import java.util.LinkedList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        LinkedList<banco> l = new LinkedList<>();
        LinkedList<banco> aux= new LinkedList<>();
        LinkedList<banco> atendidos= new LinkedList<>();
        int r=0;
        int opt=0;
        while (r==0) {
        System.out.println("\n--- MENU ATENCION AL CLIENTE ---");
        System.out.println("1) Ingresar nuevo usuario");
        System.out.println("2) Atender usuario ");
        System.out.println("3) Visualizar usuario por atender ");
        System.out.println("4) Visualizar usuarios atendidos  ");
        System.out.println("5) Visualizar todos los usuarios");
        System.out.println("6) Salir");
        opt= sc.nextInt();
        switch (opt) {
            case 1:
                m.llenado(l, aux, sc);
                break;

             case 2:
                m.atender(l,atendidos);
                break;

             case 3:
                m.siguiente(l);
                break;

             case 4:
                m.mostrar(atendidos);
                break;

             case 5:
                m.mostrar(aux);
                break;

             case 6:
                System.out.println("saliendo.....");
                r=1;
                break;
        
            default:
                    System.out.println("Ingrese un valor valido ");
                break;
        }
    }
    }
    
}
