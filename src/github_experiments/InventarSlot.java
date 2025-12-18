/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

/**
 *
 * @author htiet
 */
public class InventarSlot {
    private Gut item;
    private int menge;
    
    public InventarSlot(Gut item, int menge){
        this.item = item;
        this.menge = menge;
    }
    
    public Gut getGut(){
        return item;
    }
    public int getMenge(){
        return menge;
    }
    public void setMenge(int menge){
        this.menge = menge;
    }
}
