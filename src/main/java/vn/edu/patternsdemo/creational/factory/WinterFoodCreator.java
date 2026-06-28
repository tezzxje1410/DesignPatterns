/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.factory;

/**
 *
 * @author admin
 */
public class WinterFoodCreator extends FoodCreator{

    @Override
    protected SeasonalDish createDish() {
        return new WinterDish(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
