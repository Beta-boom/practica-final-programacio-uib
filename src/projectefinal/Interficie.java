/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectefinal;

/**
 *
 * @author josep
 */
public class Interficie {
    
    // Mostra un títol per pantalla
    /**
     * Títol: mostra un títol per pantalla envoltat per #
     * @param titol Títol a mostrar
     */
    public static void titol(String titol) {
        // 1a línia
        for (int i = 0; i < 61; i++) {
            System.out.print("#");
        }
        System.out.println("#");
        
        // 2a línia
        System.out.print("#   ");
        System.out.print(titol);
        char [] titolArray = titol.toCharArray();
        for (int i = 0; i < (57 - titolArray.length); i++) {
            System.out.print(" ");
        }
        System.out.println("#");
        
        // 3a línia
        for (int i = 0; i < 61; i++) {
            System.out.print("#");
        }
        System.out.println("#");
    }
    
    // Mètodes de menú
    
    /**
     * Menú: mostra un menú per pantalla amb input per part de l'usuari. Combina amb Interficie.titol().
     * @param opcions Un array ordenat d'String amb les opcions a mostrar per pantalla. A la darrera posició hi ha d'haver la opció "s" per sortir o tornar enrere. Està preparat per a posar fins a 9 opcions.
     * @return Torna el nombre de posició de la opció a l'array donat per paràmetre. (e.g. si l'usuari selecciona la opció 3, el mètode torna 2).
     */
    public static int menu(String[] opcions) {
        int nOpcions = opcions.length;
        // Línies d'opcions
        for (int i = 0; i < (nOpcions - 1); i++) {
            System.out.print("#   " + (i + 1) + ". " + opcions[i]);
            char[] caractersOpcio = opcions[i].toCharArray();
            for (int o = 0; o < (54 - caractersOpcio.length); o++) {
                System.out.print(" ");
            }
            System.out.println("#");
        }
        // Línia de la darrera opció
        System.out.print("#   " + "s. " + opcions[nOpcions - 1]);
        for (int o = 0; o < 48; o++) {
            System.out.print(" ");
        }
        System.out.println("#");

        for (int i = 0; i < 61; i++) {
            System.out.print("#");
        }
        System.out.println("#\n");

        char[] opcioArray;
        char opcio;
        while (true) { // Un poc cutre el while true.
            System.out.print("Introdueix l'opció desitjada (");
            for (int i = 1; i < nOpcions; i++) {
                System.out.print(i + "|");
            }
            System.out.print("s): ");
            opcioArray = LT.readLineChar();

            if (opcioArray.length == 1) { // Si l'usuari només ha introduït un caràcter.
                opcio = opcioArray[0];
                if (opcio == 's' || opcio == 'S') {
                    return nOpcions - 1;
                } else if (opcio > 48 && opcio <= 57) { // Si és un nombre
                    int nOpcio = ((int) opcio) - 48;
                    if (nOpcio > 0 && nOpcio < nOpcions) {
                        return nOpcio - 1;
                    } else {
                        System.out.println("Número invàlid");
                    }
                } else {
                    System.out.println("Selecció invàlida. S'ha seleccionat una lletra: '" + opcio + "'");
                }
            } else {
                System.out.println("Selecció invàlida. S'han introduït massa caràcters (" + opcioArray.length + ").");
            }
        }
    }
    
    // MILLORA DE MODULARITAT: Es podria posar un selector d'opcions com a mètode separat.
}
