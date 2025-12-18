/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

/**
 *
 * @author htiet
 */
public class Ort {
    private String name_;
    private boolean istStadt_;
    private Gut[] bietetAn_;
    private float[] interesse_;
    private ReiseZiel[] reiseZiele_;
    private Tatigkeit[] taetigkeiten_;
    
    public Ort(String name, boolean istStadt, Gut[] bietetAn, ReiseZiel[] reiseZiele, Taetigkeit[] taetigkeiten) {
        name_ = name;
        istStadt_ = istStadt;
        bietetAn_ = bietetAn;
        reiseZiele_ = reiseZiele;
        taetigkeiten_ = taetigkeiten;
        interesse_ = new float[bietetAn.length];
    }
    
    public Gut[] zeigeVerkaufOptionen() {
        return bietetAn_;
    }
    public ReiseZiel[] zeigeReiseZiele() {
        return reiseZiele_;
    }
        public void update() {
    }
}
