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
        char[] caractersSortir = opcions[nOpcions - 1].toCharArray();
        for (int o = 0; o < (54 - caractersSortir.length); o++) {
            System.out.print(" ");
        }
        System.out.println("#");

        for (int i = 0; i < 61; i++) {
            System.out.print("#");
        }
        System.out.println("#\n");
        
        return selector("Introdueix l'opció desitjada", nOpcions, true);
    }
    
    /**
     * Selector. Li fa una pregunta a l'usuari i li demana que contesti una opció.
     * @param pregunta Pregunta que se li fa a l'usuari.
     * @param nOpcions Pensat per emprar-se amb array.length. D'aquesta manera es correspondrà la opció amb la posició.
     * @param sortir Determina si es mostrarà una opció s per sortir o tornar enrere.
     * @return Torna la opció seleccionada manco 1. Si es decideix sortir es tornarà la "darrera posició de l'array".
     */
    public static int selector(String pregunta, int nOpcions, Boolean sortir) {
        char[] input;
        char opcio;
        while (true) { // Un poc cutre el while true.
            System.out.print(pregunta + " (");
            if (sortir) {
                for (int i = 1; i < nOpcions; i++) {
                    System.out.print(i + "|");
                }
                System.out.print("s): ");
            } else {
                for (int i = 1; i <= nOpcions; i++) {
                    System.out.print(i);
                    if (i != nOpcions) {
                        System.out.print("|");
                    } else {
                        System.out.print("): ");
                    }
                }
            }
            
            input = LT.readLineChar();

            if (input.length == 1) { // Si l'usuari només ha introduït un caràcter.
                opcio = input[0];
                if (sortir && (opcio == 's' || opcio == 'S')) { // Si se pot sortir i s'ha triat sortir.
                    return nOpcions - 1;
                } else if (opcio > 48 && opcio <= 57) { // Si és un nombre
                    int opcioNum = ((int) opcio) - 48;
                    if (opcioNum > 0 && opcioNum <= nOpcions) {
                        if (!sortir || sortir && opcioNum != nOpcions) {
                            return opcioNum - 1;
                        } else {
                            System.out.println("Número invàlid");
                        }
                            
                    } else {
                        System.out.println("Número invàlid");
                    }
                } else {
                    System.out.println("Selecció invàlida. S'ha seleccionat una lletra: '" + opcio + "'");
                }
            } else {
                System.out.println("Selecció invàlida. S'han introduït massa caràcters (" + input.length + ").");
            }
        }   
    }
    
    /**
     * yesno. Fa una pregunta de sí o no.
     * @param pregunta Pregunta de sí o no a fer a l'usuari.
     * @return True si sí, false si no.
     */
    public static Boolean yesno(String pregunta) {
        char[] input;
        char lletra;
        System.out.print(pregunta + " (s/n): ");
        
        input = LT.readLineChar();

        while (true) { // canviar el while true
            
            if (input.length == 1) { // Si l'usuari només ha introduït un caràcter.
                lletra = input[0];
                switch (lletra) {
                    case 'y':
                    case 'Y':
                    case 's':
                    case 'S':
                    case '1':
                        return true;
                    case 'n':
                    case 'N':
                    case '0':
                        return false;
                    default:
                        System.out.println("Selecció invàlida. S'ha escrit 's' o 'n'?");
                        break;
                }
            } else {
                if (input.length == 0) {
                    System.out.println("Selecció nul·la. Introdueix un caràcter per seleccionar una opció.");
                } else {
                    System.out.println("Selecció invàlida. S'han introduït massa caràcters (" + input.length + ").");
                } 
                System.out.print(pregunta + " (s/n): ");
                input = LT.readLineChar();
            }
        }   
    }
}
