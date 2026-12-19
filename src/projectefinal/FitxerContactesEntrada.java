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
public class FitxerContactesEntrada {
    
    private FileReader fr;
    private BufferedReader br;
    private String nomfitxer;
    /*private FileWriter fw;
    private BufferedWriter bw;*/
    
    public FitxerContactesEntrada(String fitxer) throws Exception {
        nomfitxer = fitxer;
    }

    // Mètodes privats obre i tanca. S'han d'invocar tots dos als altres mètodes.
    private void obre() throws Exception {
        fr = new FileReader(nomfitxer);
        br = new BufferedReader(fr);
    }
    private void tanca() throws Exception {
        br.close();
        fr.close();
    }
    
    
    public Contacte toContact() throws Exception {
        char[] array = br.readLine().toCharArray();
        int i = 0;
        String llinatges = "";
        while (i < array.length && array[i] != ',') {
            llinatges += array[i++];
        }
        
        i++;
        String nom = "";
        while (i < array.length && array[i] != ',') {
            nom += array[i++];
        }
        
        i++;
        
        String numero = "";
        while (i < array.length && array[i] != ',') {
            numero += array[i++];
        }
        i++;
        String mail = "";
        while (i < array.length && array[i] != '\n') {
            mail += array[i++];
        }
        
        Contacte contacte = new Contacte(llinatges, nom, numero, mail);
        return contacte;
        
    }
    
    // Para el yo del futuro
    /*private String llegeixCamp(char[] arrayLinia) {
        
    }*/
}
