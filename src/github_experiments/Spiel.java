/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

/**
 *
 * @author htiet
 */
public class Spiel {
    private int tageszaehler_;
    private int maxTageszaehler_;
    private int maxLebenspunkte_;
    private Spieler[] spielerListe_;
    private Ort[] map_;
    private Gut[] gueter_;
    
    public Spiel(int maxTageszaehler, int maxLebenspunkte, Spieler[] spielerListe, Ort[] map, Gut[] gueter) {
        tageszaehler_ = 0;
        maxTageszaehler_ = maxTageszaehler;
        maxLebenspunkte_ = maxLebenspunkte;
        spielerListe_ = spielerListe;
        map_ = map;
        gueter_ = gueter;
    }
        
    public void tagUeberspringen() {
    }
    public void mehrereTageUeberspringen(int tage) {
    }
    public void beendeSpiel() {
}
    
}
