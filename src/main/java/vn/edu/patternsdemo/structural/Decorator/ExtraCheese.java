/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Decorator;

import vn.edu.patternsdemo.structural.Composite.MenuComponent;

/**
 *
 * @author tincu
 */
public class ExtraCheese extends ToppingDecorator {

    public ExtraCheese(MenuComponent component) {
        super(component);
    }

    @Override
    public double getPrice() {
        return baseComponent.getPrice() + 15000;
    }

    public String getName() {
        return baseComponent.getName() + " + Thêm Phô Mai Béo Ngậy";

    }
}
