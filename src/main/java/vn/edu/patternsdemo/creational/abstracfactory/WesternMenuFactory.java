/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.abstracfactory;

/**
 *
 * @author admin
 */
public class WesternMenuFactory implements MenuFactory {

    @Override
    public Drink createDrink() {
        return new WesternDrink();
    }

    @Override
    public Food createFood() {
        return new WesternFood();
    }

}
