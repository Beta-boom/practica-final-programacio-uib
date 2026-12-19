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
public class FitxerContactesSortida {
    
    private FileWriter fw;
    private BufferedWriter bw;
    private String nomfitxer;
    /*private FileWriter fw;
    private BufferedWriter bw;*/
    
    public FitxerContactesSortida(String fitxer) throws Exception {
        nomfitxer = fitxer;        
    }
    
    public void obre() throws Exception {
        fw = new FileWriter(nomfitxer);
        bw = new BufferedWriter(fw);
    }
    
    public void afegeix(Contacte contacte) throws Exception {
        String[] dades = contacte.dades();
        int i = 0;
        while (i < dades.length - 1) {
            afegeixCamp(dades[i++], false);
        }
        
        afegeixCamp(dades[i], true);
    }
    private void afegeixCamp(String dada,Boolean campFinal) throws Exception {
        bw.write(dada);
        if (campFinal) {
            bw.write('\n');
        } else {
            bw.write(',');
        }
    }
    
    public void tanca() throws Exception {
        bw.close();
        fw.close();
    }

    
}
