/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.structural.Adapter;

/**
 *
 * @author tincu
 */
public class MomoPaymentAdapter implements OrderPayment {

    private ThirdPartyMomoAPI momoSdk = new ThirdPartyMomoAPI();

    @Override
    public String executePay(double amount) {
        // Ép kiểu/chuyển đổi dữ liệu từ double sang int để tương thích với SDK bên thứ ba
        int convertedMoney = (int) amount;
        return momoSdk.makeDeposit(convertedMoney);
    }
}
