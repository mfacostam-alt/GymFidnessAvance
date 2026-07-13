
package gymfidness;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Ejercicios {
    
    public enum tipo {
        pierna,
        gluteos,
        espalda,
        hombros,
        pecho,
        brazo,
        abdominales
    }
    
    public void mostrarEjercicios(){
        
        ArrayList<String> pierna = new ArrayList<>();
        pierna.add("Sentadillas ");
        pierna.add("Zancadas ");
        pierna.add("Peso muerto ");
        pierna.add("Elevacion talones ");
        pierna.add("Prensa pierna ");

        ArrayList<String> gluteos = new ArrayList<>();
        gluteos.add("Hip Thrust ");
        gluteos.add("Sentadilla sumo ");
        gluteos.add("Patada gluteo ");
        gluteos.add("Lunges ");
        gluteos.add("Glute Bridge ");

        ArrayList<String> pecho = new ArrayList<>();
        pecho.add("Flexiones ");
        pecho.add("Press mancuerna ");
        pecho.add("Press inclinado ");
        pecho.add("Aperturas ");
        pecho.add("Fondos paralelas ");

        ArrayList<String> espalda = new ArrayList<>();
        espalda.add("Jalon al pecho ");
        espalda.add("Mancuerna ");
        espalda.add("Dominadas ");
        espalda.add("Remo polea baja ");
        espalda.add("Jalon brazos rectos ");

        ArrayList<String> brazo = new ArrayList<>();
        brazo.add("Curl biceps mancuernas ");
        brazo.add("Fondos triceps ");
        brazo.add("Curl martillo ");
        brazo.add("Copa triceps ");
        brazo.add("Diamante ");

        ArrayList<String> abdominales = new ArrayList<>();
        abdominales.add("Plancha ");
        abdominales.add("Elevacion pierna ");
        abdominales.add("Crunch ");
        abdominales.add("Bicicleta al aire ");
        abdominales.add("Heel taps ");

        ArrayList<String> hombros = new ArrayList<>();
        hombros.add("Press militar ");
        hombros.add("Elevacion lateral ");
        hombros.add("Elevacion frontal ");
        hombros.add("Pajaros ");
        hombros.add("Press arnold ");
    

        System.out.println("Ejercicios de Pierna:");
        for (int i = 0; i < pierna.size(); i++) { System.out.println(pierna.get(i)); }

        System.out.println("\nEjercicios de Gluteos:");
        for (int i = 0; i < gluteos.size(); i++) { System.out.println(gluteos.get(i)); }
        
        System.out.println("\nEjercicios de Pecho:");
        for (int i = 0; i < pecho.size(); i++) { System.out.println(pecho.get(i)); }
        
        System.out.println("\nEjercicios de Espalda:");
        for (int i = 0; i < espalda.size(); i++) { System.out.println(espalda.get(i)); }
        
        System.out.println("\nEjercicios de Brazo:");
        for (int i = 0; i < brazo.size(); i++) { System.out.println(brazo.get(i)); }
        
        System.out.println("\nEjercicios de Abdominales:");
        for (int i = 0; i < abdominales.size(); i++) { System.out.println(abdominales.get(i)); }
        
        System.out.println("\nEjercicios de Hombros:");
        for (int i = 0; i < hombros.size(); i++) { System.out.println(hombros.get(i)); }
    }

    public void consultarEjercicios(){
        Scanner scanner = new Scanner(System.in);
        String tipo;

        HashMap<String, String> ejecuciones = new HashMap<>();


        ejecuciones.put("pierna", 
            "Sentadillas: Baja la cadera como al sentarte y manten la espalda recta\n" +
            "Zancadas: Da un paso largo y baja hasta doblar las rodillas a 90 grados \n" +
            "Peso muerto: Flexiona la cadera manteniendo la espalda recta y el peso pegado a las piernas \n" +
            "Elevacion talones: Ponte de puntillas y baja de forma controlada \n" +
            "Prensa pierna: Empuja la plataforma con los pies sin bloquear las rodillas ");

        ejecuciones.put("gluteos", 
            "Hip Thrust: Eleva cadera apoyando espalda alta \n" +
            "Sentadilla sumo: Pies muy abiertos, baja cadera \n" +
            "Patada gluteo: Patea atras y arriba \n" +
            "Lunges: Paso largo, dobla rodillas \n" +
            "Glute Bridge: Tumbado boca arriba, eleva cadera ");

        ejecuciones.put("pecho", 
            "Flexiones: Cuerpo recto, baja y sube empujando el suelo \n" +
            "Press mancuerna: Tumbado, empuja las mancuernas hacia arriba \n" +
            "Press inclinado: Banco inclinado, empuja el peso hacia arriba \n" +
            "Aperturas: Tumbado, abre y cierra brazos de forma semicircular \n" +
            "Fondos paralelas: Suspendete en barras, dobla brazos y baja torso ");

        ejecuciones.put("espalda", 
            "Jalon al pecho: Tira de la barra hacia la parte alta del pecho \n" +
            "Mancuerna: Flexiona el codo llevando la mancuerna hacia la cadera \n" +
            "Dominadas: Cuelgate de una barra y sube la barbilla superandola \n" +
            "Remo polea baja: Tira del agarre hacia tu abdomen manteniendo la espalda recta \n" +
            "Jalon brazos rectos: Lleva la barra hacia los muslos sin doblar los codos ");

        ejecuciones.put("brazo", 
            "Curl biceps mancuernas: Sube mancuernas girando palmas arriba \n" +
            "Fondos triceps: Manos atras en banco, dobla y estira codos \n" +
            "Curl martillo: Sube mancuernas con palmas mirandose \n" +
            "Copa triceps: Extiende mancuerna desde atras de la cabeza \n" +
            "Diamante: Flexiones con manos juntas formando un triangulo ");

        ejecuciones.put("abdominales", 
            "Plancha: Manten el cuerpo recto apoyado en antebrazos y puntas de pies \n" +
            "Elevacion pierna: Tumbado boca arriba, sube y baja las piernas estiradas \n" +
            "Crunch: Tumbado boca arriba, eleva ligeramente el torso apretando el abdomen \n" +
            "Bicicleta al aire: Tumbado, acerca codo a rodilla contraria alternando lados \n" +
            "Heel taps: Tumbado, balancea el torso de lado a lado tocando tus talones ");

        ejecuciones.put("hombros", 
            "Press militar: Empuja el peso verticalmente sobre la cabeza \n" +
            "Elevacion lateral: Sube los brazos hacia los lados como alas \n" +
            "Elevacion frontal: Sube los brazos rectos hacia el frente \n" +
            "Pajaros: Tronco inclinado adelante, abre brazos hacia los lados \n" +
            "Press arnold: Sube el peso girando las palmas hacia el frente ");

        while (true) {
            System.out.println("\nQue ejecucion de ejercicios desea visualizar? "
                    + "(pierna, gluteos, espalda, hombros, pecho, brazo, abdominales) ('salir')");
            tipo = scanner.nextLine().trim().toLowerCase();
            
            if (tipo.equalsIgnoreCase("salir")) {
                break;
            }

            if (ejecuciones.containsKey(tipo)) {
                System.out.println(ejecuciones.get(tipo));
            } else {
                System.out.println("La opcion es inexistente");
            }
        }
     }
    public void crearRutina(){
        
    }
    
    public void exportarRutina(){
        
    }
  }


