package com.relatosdepapel.msbookspayments.controller;

import lombok.Data;

@Data
public class PurchaseRequest {
    private Long bookId;
    private int quantity;
    private String buyerName;

}
