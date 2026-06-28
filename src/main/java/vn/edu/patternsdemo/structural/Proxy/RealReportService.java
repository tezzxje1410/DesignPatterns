/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Proxy;

/**
 *
 * @author tincu
 */
class RealReportService implements ReportService {

    @Override
    public String viewRevenueReport(int storeId) {
        return "Truy xuat du lieu nhay cam: Doanh thu cua cua hang so " + storeId + " la 45,000,000 VND.";
    }
}
