/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Bridge;

/**
 *
 * @author tincu
 */
public abstract class MenuAbstraction {

    protected DisplayPlatform platform;

    public MenuAbstraction(DisplayPlatform platform) {
        this.platform = platform;
    }

    public abstract String display();
}
