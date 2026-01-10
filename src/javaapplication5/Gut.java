/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

/**
 *
 * @author jakob
 */
public class Gut {
    
    private String name_;
    private int preis_;
    private float gewicht_;
    private boolean istWare_;
    private boolean istLebensmittel_;
    
    
    public Gut(String name,int preis,float gewicht,boolean istWare,boolean istLebensmittel){
        
      name_=name;
      preis_=preis;
      istWare_=istWare;
      istLebensmittel_=istLebensmittel;  
    }

    public String getName_() {
        return name_;
    }

    public int getPreis_() {
        return preis_;
    }

    public float getGewicht_() {
        return gewicht_;
    }

    public boolean isIstWare_() {
        return istWare_;
    }

    public boolean isIstLebensmittel_() {
        return istLebensmittel_;
    }
}


    