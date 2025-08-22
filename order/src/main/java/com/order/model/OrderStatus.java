package com.order.model;

import lombok.Getter;

@Getter
public enum OrderStatus {
    PENDING("beklemede"),
    COMPLETED("tamamlandı"),
    CANCELLED("iptal edildi");

    private String label;
    OrderStatus(String label) {
        this.label = label;
    }
}
