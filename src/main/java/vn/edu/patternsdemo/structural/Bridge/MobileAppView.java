/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Bridge;

/**
 *
 * @author tincu
 */
public class MobileAppView implements DisplayPlatform {

    @Override
    public void renderUI(String menuType) {
        System.out.println("[Mobile UI] Hiển thị lưới trượt cho " + menuType);
    }
}
