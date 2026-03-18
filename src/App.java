import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        Short corto1 = new Short(); //esto es instanciar la clase: sacar un objeto
        
        //Instanciar dos objetos de la clase Short usando el constructor por defecto y el constructor con parámetros
        System.out.print("Ingrese el autor: ");
        String autor = sc.nextLine();
        System.out.print("Ingrese el titulo: ");
        String titulo = sc.nextLine();

        Short corto2 = new Short(autor, titulo);
        
        System.out.println(corto2.getAutor());

        System.out.println(corto2.getTitulo()); 
        
        System.out.println(corto2.getVistas());

        //Instanciar dos objetos de la clase Vuelo usando el constructor por defecto y el constructor con parámetros

        Vuelo v1 = new Vuelo();

        System.out.print("Ingrese origen: ");
        String origen = sc.nextLine();
        System.out.print("Ingrese destino: ");
        String destino = sc.nextLine();
        System.out.print("Ingrese fecha de viaje: ");
        String fecha = sc.nextLine();
        System.out.print("Cuantos pasajeros: ");
        int pasajeros = sc.nextInt();

        Vuelo v2 = new Vuelo(origen, destino, fecha, pasajeros);

        System.out.println(v2.getOrigen());
        System.out.println(v2.getDestino());
        System.out.println(v2.getFecha());
        System.out.println(v2.getPasajeros());
        
        sc.close();

        //Escribir por consola los atributos de los objetos. Tip: Debes acceder a los atributos usando métodos getters
        //ejemplo: System.out.PrintLn( miVuelo.getOrigen() );
    }
}
