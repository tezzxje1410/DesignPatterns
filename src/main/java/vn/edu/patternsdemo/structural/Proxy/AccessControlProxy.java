/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Proxy;

/**
 *
 * @author tincu
 */
public class AccessControlProxy implements ReportService {

    private RealReportService realService = new RealReportService();
    private String userRole;

    public AccessControlProxy(String role) {
        this.userRole = role;
    }

    @Override
    public String viewRevenueReport(int storeId) {
        // Kiểm tra quyền hạn của User trước khi ủy nhiệm cho RealService xử lý
        if ("ADMIN".equalsIgnoreCase(userRole) || "STORE_OWNER".equalsIgnoreCase(userRole)) {
            return "[Proxy - Chấp thuận] " + realService.viewRevenueReport(storeId);
        } else {
            return "[Proxy - Tu choi] LOI BAO MAT: Quyen truy cap bi tu choi! Tai khoan chu vu [" + userRole + "] khong co tham quyen.";
        }
    }
}
