/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectefinal;
import java.io.*;

/**
 *
 * @author josep
 */
public class Fitxer {
    final static char SEPARADOR = ','; // S'ha de canviar tant a Fitxer com a Contacte
    final static char SALT = '\n'; // Íd.
    
    final static int MAX = 100; // S'han de fer comprovacions per evitar sortir-se del màxim.
    private String nomfitxer;
    
    private FileWriter fw;
    private BufferedWriter bw;
    
    private FileReader fr;
    private BufferedReader br;
    /*private FileWriter fw;
    private BufferedWriter bw;*/
    
    public Fitxer(String fitxer) {
        nomfitxer = fitxer;       
    }
    
    /* 
        Mètodes privats obre i tanca. S'han d'invocar tots dos als altres mètodes del fitxer
    */
    
    private void obreEscriu() throws Exception {
        fw = new FileWriter(nomfitxer, true);
        bw = new BufferedWriter(fw);
    }
    private void tancaEscriu() throws Exception {
        bw.close();
        fw.close();
    }
    
    /*
     *  MÈTODES D'ESCRIPTURA
     */
    
    /**
     * afegeix. Afegeix un contacte al Fitxer com a línia. No afegirà Contacte buits.
     * @param contacte Contacte a afegir
     * @throws Exception 
     */
    public void afegeix(Contacte contacte) throws Exception {
        if (!contacte.esBuit()) {
            this.obreEscriu();
            String[] dades = contacte.dades();
            int i = 0;
            while (i < (dades.length - 1)) {
                afegeixCamp(dades[i++], false);
            }
            afegeixCamp(dades[i], true);
            this.tancaEscriu();
        } else {
            System.out.println("\nERROR: No he pogut escriure el contacte. S'ha introduït un contacte buit o sense nom?\n");
        }
        // IMPLEMENTAR UN "VOLS TORNAR A PROVAR?"
    }
    
    /**
     * afegeixCamp. Escriu una String al Fitxer.
     * @param dada String a escriure al Fitxer
     * @param campFinal true si s'ha de fer un salt de línia (si és el darrer camp), fals per afegir un SEPARADOR.
     * @throws Exception 
     */
    private void afegeixCamp(String dada, Boolean campFinal) throws Exception {
        bw.write(dada);
        if (campFinal) {
            bw.write(SALT);
        } else {
            bw.write(SEPARADOR);
        }
    }

    /*
     *      MÈTODES DE LECTURA
     */
    
    
    private void obreLect() throws Exception {
        fw = new FileWriter(nomfitxer, true);
        bw = new BufferedWriter(fw);
    }
    private void tancaLect() throws Exception {
        bw.close();
        fw.close();
    }
    
    /**
     * toContact. Torna un Contacte segons les dades del fitxer. 
     * @return Contacte, llegit del fitxer.
     * @throws Exception 
     */
    private int o = 0;
    
    public Contacte toContact() throws Exception {
        String linia = br.readLine();
        if (linia == null) { // Si la línia és buida, aturam i tornam un contacte buit.
            Contacte buit = new Contacte("", "", "", "");
            return buit;
        }
        char[] array = linia.toCharArray();
        String llinatges = llegeixCamp(array);
        String nom = llegeixCamp(array);
        String numero = llegeixCamp(array);
        String mail = llegeixCamp(array);
        o = 0;
        Contacte contacte = new Contacte(llinatges, nom, numero, mail);
        return contacte;  
    }
    private String llegeixCamp(char[] arrayLinia) {
        String camp = "";
        while (o < arrayLinia.length && arrayLinia[o] != SEPARADOR && arrayLinia[o] != SALT) {
            camp += arrayLinia[o++];
        }
        o++;
        return camp;
    }
    
    public Contacte[] toContactArray() throws Exception {
        
        Contacte[] contactes = new Contacte[MAX];
        this.obreLect();
        
        int i = 0;
        while (!contactes[i].esBuit() && i < contactes.length) {
            contactes[i++] = this.toContact();
        }
        
        this.tancaLect();
        return contactes;
    }
}
