/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.singleton;

/**
 *
 * @author admin
 */
public class AppConfig {

    private static volatile AppConfig instance;
    private String databaseUrl;
    private String storeName;
    private double vatRate;

    private AppConfig() {
        this.databaseUrl = "jdbc:postgresql://localhost:5432/my_db";
        this.storeName = "ABC store";
        this.vatRate = 0.08;
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }
    public String getDatabaseUrl(){
        return databaseUrl;
    }
    
    public String getStoreName(){
        return storeName;
    }

    /**
     * @return the vatRate
     */
    public double getVatRate() {
        return vatRate;
    }
    
}
