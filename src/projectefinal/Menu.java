/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectefinal;

/**
 *  Alternativa per al menú
 * @author josep
 */
public class Menu {
    private String[] opcions;
    private String titol;
    
    public Menu(String titol, String[] opcions) {
        this.opcions = opcions;
        this.titol = titol;
    }
    
    public void mostra() {
        Interficie.titol(this.titol);
        Interficie.menu(this.opcions);
    }
    
}
