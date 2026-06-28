/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author tincu
 */
public class TagFactory {

    private static final Map<String, IngredientTag> tagCache = new HashMap<>();

    public static IngredientTag getTag(String name, String icon) {
        IngredientTag tag = tagCache.get(name);
        if (tag == null) {
            tag = new IngredientTag(name, icon);
            tagCache.put(name, tag);
            System.out.println("-> Khởi tạo vùng nhớ mới cho thẻ Tag: " + name);
        }
        return tag;
    }
    public static int getCacheSize() {
        return tagCache.size();
    }
}
