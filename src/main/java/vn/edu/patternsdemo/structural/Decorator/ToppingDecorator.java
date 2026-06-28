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
public abstract class ToppingDecorator implements MenuComponent {

    protected MenuComponent baseComponent;

    public ToppingDecorator(MenuComponent component) {
        this.baseComponent = component;
    }
}
