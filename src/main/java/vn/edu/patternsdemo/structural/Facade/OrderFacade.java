/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Facade;

/**
 *
 * @author tincu
 */
public class OrderFacade {

    private StockService stock = new StockService();
    private SmsService sms = new SmsService();
    private InvoiceService invoice = new InvoiceService();

    public String quickPlaceOrder(String item, String user) {
        StringBuilder result = new StringBuilder();
        if (stock.checkStock(item)) {
            result.append("-> [Facade] Bat dau kich hoat he thong con:\n");
            result.append("   + ").append(invoice.generateInvoice()).append("\n");
            result.append("   + ").append(sms.sendNotification(user)).append("\n");
            result.append("-> [Facade] Xu ly don hang hoan tat sieu toc.");
        } else {
            result.append("-> [Facade] Thong bao: San pham da het hang!");
        }
        return result.toString();
    }
}
