/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.edu.patternsdemo.creational.builder;

import java.util.List;

/**
 *
 * @author tincu
 */
public class Order {

    private final String customerName;
    private final List<String> items;
    private final String note;
    private final String couponCode;
    private final String deliveryTime;

    private Order(OrderBuilder builder) {
        this.customerName = builder.customerName;
        this.items = builder.items;
        this.note = builder.note;
        this.couponCode = builder.couponCode;
        this.deliveryTime = builder.deliveryTime;
    }

    public static class OrderBuilder {

        private final String customerName; // Bắt buộc
        private final List<String> items; // Bắt buộc
        private String note = "";
        private String couponCode = "";
        private String deliveryTime = "Giao ngay";

        public OrderBuilder(String customerName, List<String> items) {
            this.customerName = customerName;
            this.items = items;
        }

        public OrderBuilder setNote(String note) {
            this.note = note;
            return this;
        }

        public OrderBuilder setCouponCode(String coupon) {
            this.couponCode = coupon;
            return this;
        }

        public OrderBuilder setDeliveryTime(String time) {
            this.deliveryTime = time;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<String> getItems() {
        return items;
    }

    public String getNote() {
        return note;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public String getDeliveryTime() {
        return deliveryTime;
    }
}
