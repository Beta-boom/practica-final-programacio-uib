/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projectefinal;

/**
 *
 * @author josep
 */
public class ProjecteFinal {

    /**
     * @param args the command line arguments
     */
    public static void mostraMenu() {
        // 1a línia
        for (int i = 0; i < 61; i++) {
            System.out.print("#");
        }
        System.out.println("#");
        
        // 2a línia
        System.out.print("#   ");
        System.out.println();
    }
    
    
    
    
    
    /**
     * 
     * @param . Afegeix la string que descrigui la opció. 
     */
    
    public static void mostraOpcio(String opcio) {
        char[] lletres = opcio.toCharArray();
        int espaisRestants = 0;
        
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Interficie.titol("ANTONI OLIVER TOMÀS");
        
        // Cream el menú principal
        
        String[] opcions = new String[5];
        opcions[0] = "Consultar tots els contactes";
        opcions[1] = "Afegir un contacte nou";
        opcions[2] = "Cercar un contacte";
        opcions[3] = "Trobar contactes duplicats";
        opcions[4] = "Sortir";
        
        int seleccio = Interficie.menu(opcions);
        
        Menu menuPrincipal = new Menu("Menú d'exemple", opcions);
        menuPrincipal.mostra();
        
        // Ja no és necessari, el propi subprograma ja ho fa per si mateix
        if (seleccio == -1) {
            System.out.println("ERROR EN LA SELECCIÓ: S'ha triat un caràcter invàlid");
        } else if (seleccio == opcions.length) {
            System.out.println("Has seleccionat " + seleccio + " (Segons l'array)");
            System.out.println("S'ha triat la darrera opció.");
        } else {
            System.out.println("Has seleccionat " + seleccio + " (Segons l'array)");
        }
    }
    
}
