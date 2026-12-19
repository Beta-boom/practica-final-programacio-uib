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
    /*private FileWriter fw;
    private BufferedWriter bw;*/
    
    public FitxerContactesEntrada(String fitxer) throws Exception {
        
        fr = new FileReader(fitxer);
        br = new BufferedReader(fr);
        
    }
    
    public void toContact() throws Exception {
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
        
        System.out.println(llinatges);
        System.out.println(nom);
        System.out.println(numero);
        System.out.println(mail);
        
    }
    
    public void tanca() throws Exception {
        br.close();
        fr.close();
    }

    
}
