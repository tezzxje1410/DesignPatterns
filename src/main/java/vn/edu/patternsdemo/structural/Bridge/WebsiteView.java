/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Bridge;

/**
 *
 * @author tincu
 */
public class WebsiteView implements DisplayPlatform {

    public void renderUI(String menuType) {
        System.out.println(
                "[Web UI] Hiển thị danh mục tab ngang cho " + menuType);
    }
}
