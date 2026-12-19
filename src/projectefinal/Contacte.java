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
    
    private String nom;
    private String llinatge;
    private String tel;
    private String mail;
    
    public Contacte(String llinatge, String nom, String tel, String mail) {
        this.llinatge = llinatge;
        this.nom = nom;
        this.tel = tel;
        this.mail = mail;
    }
    
    public static void consulta(Contacte[] array) {
        int i = 0;
        while (i < array.length) { // Afegir més condicions per no trobar contactes buits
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
