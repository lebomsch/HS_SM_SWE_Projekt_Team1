/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

import java.util.ArrayList;

/**
 *
 * @author htiet
 */
public class Spieler {
    private final int START_LEBENSPUNKTE = 100;
    private final int START_GOLDPUNKTE = 100;
    private final float START_KAPAZITAT = 1000;
    
    private String name;
    private int lebenspunkte;
    private int goldpunkte;
    private float kapazitat;
    private Ort standort;
    private ArrayList<InventarSlot> inventar;
    
    public Spieler(String name, Ort startOrt){
        this.name = name;
        lebenspunkte = START_LEBENSPUNKTE;
        goldpunkte = START_GOLDPUNKTE;
        kapazitat = START_KAPAZITAT;
        standort = startOrt;
        inventar = new ArrayList<InventarSlot>();
    }
    
    public void reiseNach(Ort zielOrt){
        ReiseZiel[] ziele = standort.zeigeReiseZiele();
        for(ReiseZiel i : ziele){
            if(zielOrt == i.getZiel_()){
                standort = zielOrt;
                Spiel.mehrereTageUberspringen(i.getDistanz_()); //wie auf Spiel zugreifen?
                break;
            }
        }
    }
    public void kaufeWare(int ware, int menge){
        Gut[] guter = Spiel.getGuter();
        int preis = guter[ware].getPreis() * menge;
        if(preis <= goldpunkte){
            boolean m = false;
            goldpunkte -= preis;
            for(InventarSlot i : inventar){
                if(i.getGut() == guter[ware]){
                    i.setMenge(i.getMenge() + menge);
                    m = true;
                    break;
                }
            }
            if(!m){
                inventar.add(new InventarSlot(guter[ware], menge));
            }
            Spiel.tagUberspringen();
        }else{
            //fehlermeldung
        }
    }
    public void verkaufeWare(int ware, int menge){
        Gut[] guter = Spiel.getGuter();
        float[] interesse = standort.getInteresse();
        
        for(InventarSlot i : inventar){
            if(i.getGut() == guter[ware]){
                if(i.getMenge() <= menge){
                    i.setMenge(i.getMenge() - menge);
                    goldpunkte += guter[ware].getPreis() * interesse[ware] * menge;
                    Spiel.tagUberspringen();
                }else{
                    //fehlermeldung
                }
                
                break;
            }
        }
    }
    public Gut[] zeigeLebensmittel(){
        ArrayList<Gut> lebensmittel = new ArrayList<Gut>();
        
        for(InventarSlot i : inventar){
            if(i.getGut().getIstLebensmittel()){
                lebensmittel.add(i.getGut());
            }
        }
        
        return (Gut[]) lebensmittel.toArray();
    }
    public void essenAusVorrat(Gut lebensmittel){
        for(InventarSlot i : inventar){
            if(i.getGut() == lebensmittel)){
                i.setMenge(i.getMenge() - 1);
                lebenspunkte += 20;
            }else{
            //fehlermeldung
            }
        }
    }
    public void essenGoldAusgeben(){
        if(goldpunkte > 0){
            goldpunkte -= 1;
            lebenspunkte += 20;
        }else{
            //fehlermeldung
        }
    }
    public void startTatigkeit(Tatigkeit tatigkeit){
        goldpunkte += tatigkeit.getLohn();
        Spiel.tagUberspringen();
    }
    
    public String getName(){
        return name;
    }
    public int getLebenspunkte(){
        return lebenspunkte;
    }
    public void setLebenspunkte(int lebenspunkte){
        this.lebenspunkte = lebenspunkte;
    }
    public int getGoldpunkte(){
        return goldpunkte;
    }
    public Ort getStandort(){
        return standort;
    }
}
