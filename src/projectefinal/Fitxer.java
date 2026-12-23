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
    final static int INCREMENT = 50;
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
    
    public void afegeix(Contacte[] contactes) throws Exception {
        int i = 0;
        while (i < contactes.length && contactes[i] != null && !contactes[i].esBuit() /*Aquesta darrera condició tal vegada sobra perquè ja la tenim en afegeix(Contacte)*/) {
            this.afegeix(contactes[i++]);
        }
    }
    
    /**
     * afegeix. Afegeix un contacte al Fitxer com a línia. No afegirà Contacte buits.
     * @param contacte Contacte a afegir
     * @throws Exception 
     * @return Retorna true si s'ha completat amb èxit. Fals si no s'ha escrit res.
     */
    
    // S'hauria de fer un mètode per comprovar que acabam amb un SALT i, de no ser-hi, afegir-lo per conservar el format del Fitxer
    
    public Boolean afegeix(Contacte contacte) throws Exception {
            if (!contacte.esBuit()) {
            this.obreEscriu();
            String[] dades = contacte.dades();
            int i = 0;
            while (i < (dades.length - 1)) {
                afegeixCamp(dades[i++], false);
            }
            afegeixCamp(dades[i], true);
            this.tancaEscriu();
            return true;
            } else {
            System.out.println("\nERROR: No he pogut escriure el contacte. S'ha introduït un contacte buit o sense nom?\n");
            return false;
        }
        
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
        fr = new FileReader(nomfitxer);
        br = new BufferedReader(fr);
    }
    private void tancaLect() throws Exception {
        br.close();
        fr.close();
    }
    
    /**
     * toContact. Torna un Contacte segons les dades del fitxer. 
     * @return Contacte, llegit del fitxer.
     * @throws Exception 
     */
    
    // Variable global per seguir el compte.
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
    
    /**
     * toContactArray. Extreu un array de Contacte del fitxer.
     * @return Array amb Contactes. Conté un sentinella al final (Contacte buit, que es pot comprovar amb Contacte.esBuit())
     * @throws Exception 
     */
    public Contacte[] toContactArray() throws Exception {
        
        Contacte[] contactes = new Contacte[MAX];
        this.obreLect();
        
        int i = 0;
        Contacte contacteActual = this.toContact();
        while (!contacteActual.esBuit()) {
            contactes[i++] = contacteActual;
            contacteActual = this.toContact();
            if (i == (contactes.length - 2)) { // -2 perquè hem de guardar lloc pel sentinella
                contactes = ampliaArray(contactes);
            }
        }
        
        // Afegim un contacte sentinella a l'array
        
        contactes[i] = new Contacte("","","","");
        
        this.tancaLect();
        return contactes;
    }
    
    private Contacte[] ampliaArray(Contacte[] arrayOriginal) {
        Contacte[] arrayNou = new Contacte[arrayOriginal.length + INCREMENT];
        
        int i = 0;
        Contacte contacte = arrayOriginal[i];
        while (i < arrayOriginal.length && contacte != null && !contacte.esBuit()) { // Revisar aquestes condicions de cara a l'entrega
            arrayNou[i++] = contacte;
            contacte = arrayOriginal[i];
        }
        
        arrayNou[i] = new Contacte("", "", "", "");
        return arrayNou;
     }
}
