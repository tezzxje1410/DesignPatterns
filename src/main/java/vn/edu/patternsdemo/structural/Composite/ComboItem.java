/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tincu
 */
public class ComboItem implements MenuComponent {

    private String comboName;
    private double discountRate = 0.10; // Giảm 10% cho cấu trúc combo
    private List<MenuComponent> children = new ArrayList<>();

    public ComboItem(String name) {
        this.comboName = name;
    }

    public void add(MenuComponent component) {
        children.add(component);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (MenuComponent component : children) {
            total += component.getPrice(); // Gọi đệ quy đa hình
        }
        return total * (1 - discountRate);
    }

    @Override
    public String getName() {
        return comboName;
    }
}
