/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tincu
 */
public class SpecialCombo implements MenuPrototype {

    private String comboName;
    private List<String> dishList;
    private double price;

    public SpecialCombo(String name, double price) {
        this.comboName = name;
        this.price = price;
        this.dishList = new ArrayList<>();
    }
// Sao chép sâu (Deep Copy) danh sách món ăn con

    @Override
    public MenuPrototype clone() {
        SpecialCombo cloned = new SpecialCombo(this.comboName, this.price);
        cloned.dishList = new ArrayList<>(this.dishList);
        return cloned;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void addDish(String dish) {
        this.dishList.add(dish);
    }

    public String getComboName() {
        return comboName;
    }

    public List<String> getDishList() {
        return dishList;
    }

    public double getPrice() {
        return price;
    }
}
