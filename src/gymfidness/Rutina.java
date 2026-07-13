
package gymfidness;

import java.util.ArrayList;
import java.util.Scanner;

public class Rutina extends Ejercicios {

    private ArrayList<String> miRutina;

    public Rutina() {
        super();
        this.miRutina = new ArrayList<>();
    }
    
    @Override
    public void crearRutina() {
        Scanner scanner = new Scanner(System.in);
        String entrada;

        System.out.println("\nEscribe el nombre de los ejercicios que deseas tener en la rutina "
                + "y que dia de la semana lo va a realizar ('salir')");//Agregar una "," para separar los ejercicios y dia

        while (true) {
            System.out.print("\nEjercicios y dia: ");
            
            entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("salir")) {
                break;
            }

            if (!entrada.isEmpty()) {
                miRutina.add(entrada); 
                System.out.println(entrada + "\nAgregado exitosamente");
            }
        }
    }
    
    @Override
    public void exportarRutina() {
        System.out.println("\nRutina:");

        if (miRutina.isEmpty()) {
            System.out.println("\nEjercicios inexistentes");
        } else {
            for (int i = 0; i < miRutina.size(); i++) {
                System.out.println((i + 1) + ". " + miRutina.get(i));
            }
        }
    }
    
}
