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
        
        String[] opcionsPrincipal = new String[6];
        opcionsPrincipal[0] = "Consultar tots els contactes";
        opcionsPrincipal[1] = "Afegir un contacte nou";
        opcionsPrincipal[2] = "Cercar un contacte";
        opcionsPrincipal[3] = "Trobar contactes duplicats";
        opcionsPrincipal[4] = "Importar un fitxer de contactes";
        opcionsPrincipal[5] = "Sortir";
        
        // Cream el menú de contacte trobat
        
        String[] opcionsTrobat = new String[4];
        opcionsTrobat[0] = "Consultar les dades del contacte";
        opcionsTrobat[1] = "Modificar les dades del contacte";
        opcionsTrobat[2] = "Esborrar el contacte";
        opcionsTrobat[3] = "Tornar al menú anterior";
        
        // Configuram el Fitxer
        
        final String nomFitxer = "agenda.txt";
        Fitxer f = new Fitxer(nomFitxer);
        
        // Aquí comença el programa de bon de veres.
        Boolean sortir = false;
        Boolean tornar;
        while (!sortir) {
            tornar = false;
            Interficie.titol("MENÚ PRINCIPAL");
            int seleccio = Interficie.menu(opcionsPrincipal);
            switch (seleccio) {
                case 0:
                    Contacte.consulta(f.toContactArray());
                    break;
                case 1:
                    Boolean afegit = false;
                    while (!afegit) {
                        Contacte contacteAfegeix = Contacte.llegeix();
                        afegit = f.afegeix(contacteAfegeix);
                        if (!afegit) {
                            afegit = !Interficie.yesno("Vols tornar-ho a intentar?");
                        }
                    }
                    break;
                case 2:
                    System.out.println("Implementació pendent");
                    /* POSSIBLE IMPLEMENTACIÓ
                    Contacte.cercaFitxer();
                    
                    o
                    
                    f.cercaContacte(Contacte.llegeixNom());
                    */
                    while (!tornar) {
                        Interficie.titol("QUÈ VOLS FER AMB EL CONTACTE CERCAT?");
                        int seleccioSub = Interficie.menu(opcionsTrobat);
                        switch (seleccioSub) {
                            case 0:
                                System.out.println("Implementació pendent");
                                break;
                            case 1:
                                System.out.println("Implementació pendent");
                                break;
                            case 2:
                                System.out.println("Implementació pendent");
                                break;
                            case 3:
                                tornar = true;
                                break;
                        }
                    }
                    break;
                case 3:
                    System.out.println("Implementació pendent");
                    break;
                case 4:
                    Interficie.titol("IMPORTA UN FITXER DE CONTACTES");
                    System.out.println("Recorda que el fitxer ha de pertànyer al directori del projecte\ni que ha de seguir el mateix format que " + nomFitxer);
                    System.out.print("\nIntrodueix el nom del fitxer a importar: ");
                    String fitxerImporta = LT.readLine();
                    Fitxer importa = new Fitxer(fitxerImporta);
                    f.afegeix(importa.toContactArray()); // S'haurien de gestionar errors com els fitxers invàlids o fitxers que no existeixin.
                    break;
                case 5:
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
