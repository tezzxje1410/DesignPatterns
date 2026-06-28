/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Bridge;

/**
 *
 * @author tincu
 */
public class VegetarianMenu extends MenuAbstraction {

    public VegetarianMenu(DisplayPlatform platform) {
        super(platform);
    }

    public String display() {
       return "Thuc don [Mon Chay] phat dong tren: " + platform.getClass().getSimpleName();
    }
}
