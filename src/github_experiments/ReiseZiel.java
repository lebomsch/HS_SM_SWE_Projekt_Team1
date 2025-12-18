/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

/**
 *
 * @author htiet
 */
public class ReiseZiel {
    private Ort ziel_;
    private int distanz_;
    
    public ReiseZiel(Ort ziel, int distanz) {
        ziel_ = ziel;
        distanz_ = distanz;
    }
    
    public Ort getZiel_() {
        return ziel_;   
    }
    public int getDistanz_() {
        return distanz_;
    }
}
