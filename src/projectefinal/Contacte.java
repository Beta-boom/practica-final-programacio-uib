/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectefinal;

/**
 *
 * @author josep
 */
public class Contacte {
    
    final static char SEPARADOR = ','; // S'ha de canviar tant a Fitxer com a Contacte
    final static char SALT = '\n'; // Íd.
    
    private String llinatge;    // Atribut 0
    private String nom;         // Atribut 1
    private String tel;         // Atribut 2
    private String mail;        // Atribut 3

    // Constructor
    public Contacte(String llinatge, String nom, String tel, String mail) {
        this.llinatge = llinatge;
        this.nom = nom;
        this.tel = tel;
        this.mail = mail;
    }
    
    /**
     * llegeix. Llegeix un contacte del teclat.
     * @return El contacte llegit.
     */
    public static Contacte llegeix() {
        Interficie.titol("AFEGEIX UN NOU CONTACTE");
        
        System.out.println("\nIntrodueix les dades del contacte que vols afegir.");
        
        System.out.print("Nom: ");
        char[] arrayNom = LT.readLineChar();
        
        System.out.print("\nLlinatges: ");
        char[] arrayLlinatges = LT.readLineChar();
        
        System.out.print("\nTelèfon: ");
        char[] arrayTel = LT.readLineChar();
        
        System.out.print("\nE-Mail: ");
        char[] arrayMail = LT.readLineChar();

        Contacte contacte = new Contacte(campString(arrayLlinatges), campString(arrayNom), campString(arrayTel), campString(arrayMail));
        return contacte;
    }
    /**
     * campString. Passa de char[] a String sense comes ni salts.
     * @param array Array de caràcters llegits del teclat.
     * @return String de dada depurada, sense separadors ni caràcters que dificultin la lectura del Fitxer.
     */
    public static String campString(char[] array) {
        int i = 0;
        String stringCamp = "";
        while (i < array.length && array[i] != SALT && array[i] != SEPARADOR) {
            stringCamp += array[i++];
        }
        return stringCamp;
    }
    
    /**
     * esBuit. Diu si un contacte és buit. No tenir nom és condició suficient per ser buit.
     * @return 
     */
    public Boolean esBuit() {
        return nom == "";
    }
    
    // Fer mètode per comprovar igualtat de camps entre contactes.
    
    /**
     * dades. Retorna un array amb les dades ordenades: llinatge,nom,tel,mail.
     * @return Array de String amb les dades ordenades.
     */
    public String[] dades() {
        String[] array = new String[4];
        
        array[0] = llinatge;
        array[1] = nom;
        array[2] = tel;
        array[3] = mail;
        
        return array;
    }
    
    public static void consulta(Contacte[] array) {
        int i = 0;
        while (i < array.length && !array[i].esBuit()) { // Afegir més condicions per no trobar contactes buits
            System.out.println("#" + (i+1));
            array[i++].mostra();
        }
    }
    
    public void mostra() {
        System.out.println("Nom: \"" + this.nom + "\"");
        System.out.println("Llinatges: \"" + this.llinatge + "\"");
        System.out.println("Telèfon: \"" + tel + "\"");
        System.out.println("E-mail: \"" + mail + "\"");
    }
    
}
