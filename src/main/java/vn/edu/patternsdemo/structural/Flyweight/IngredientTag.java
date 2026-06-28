/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Flyweight;

/**
 *
 * @author tincu
 */
public class IngredientTag {

    private final String tagName;
    private final String iconUrl;

    public IngredientTag(String name, String icon) {
        this.tagName = name;
        this.iconUrl = icon;
    }

    public String drawTag(int screenPositionX) {
        return "Ve the [" + tagName + "] tai toa do truc X: " + screenPositionX;
    }
}
