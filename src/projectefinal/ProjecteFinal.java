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
    public static void main(String[] args) throws Exception {
        
        // Cream el menú principal
        
        String[] opcionsPrincipal = new String[5];
        opcionsPrincipal[0] = "Consultar tots els contactes";
        opcionsPrincipal[1] = "Afegir un contacte nou";
        opcionsPrincipal[2] = "Cercar un contacte";
        opcionsPrincipal[3] = "Trobar contactes duplicats";
        opcionsPrincipal[4] = "Sortir";
        
        // Configuram el Fitxer
        
        final String nomFitxer = "agenda.txt";
        Fitxer f = new Fitxer(nomFitxer);
        
        // Aquí comença el programa de bon de veres.
        Boolean sortir = false;
        while (!sortir) {
            Interficie.titol("MENÚ PRINCIPAL");
            int seleccio = Interficie.menu(opcionsPrincipal);
            switch (seleccio) {
                case 0:
                    System.out.println("Implementació pendent");
                    break;
                case 1:
                    Contacte contacteAfegeix = Contacte.llegeix();
                    f.afegeix(contacteAfegeix);
                    break;
                case 2:
                    System.out.println("Implementació pendent");
                    /* POSSIBLE IMPLEMENTACIÓ
                    Contacte.cercaFitxer();
                    
                    o
                    
                    f.cercaContacte(Contacte.llegeixNom());
                    */
                    break;
                case 3:
                    System.out.println("Implementació pendent");
                    break;
                case 4:
                    sortir = true;
                    break;
                default:
                    break;
            }
        }
        
        // Prova amb classe Menu. Probablement la deprecarem...
        //Menu menuPrincipal = new Menu("MENÚ PRINCIPAL", opcionsPrincipal);
        //menuPrincipal.mostra();
    }
    
}
