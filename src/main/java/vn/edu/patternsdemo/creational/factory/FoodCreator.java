/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.factory;

/**
 *
 * @author admin
 */
public abstract class FoodCreator {
    protected abstract SeasonalDish createDish();
    
    public String serveDish(){
        SeasonalDish dish = createDish();
        return "He thong E-catering de xuat: " + dish.getSeasonalDish();
    }
    
}
