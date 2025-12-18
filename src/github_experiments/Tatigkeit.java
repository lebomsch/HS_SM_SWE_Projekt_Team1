/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package github_experiments;

/**
 *
 * @author htiet
 */
public class Tatigkeit {
    
    private String name_;
    private int lohn_;

    public Tatigkeit(String name, int lohn) {
        name_ = name;
        lohn_ = lohn;
    }

    public String getName() {
        return name_;
    }

    public int getLohn() {
        return lohn_;
    }
    
    public int starteTätigkeit(String name, int lohn, int gold,int tageszaehler){
        gold= gold+lohn;
        return gold;
    }
}
