package com.arindam.cryptoTrading.request;

import com.arindam.cryptoTrading.domain.OrderType;
import lombok.Data;

@Data
public class CreateOrderRequest {
    private String coinId;
    private double quantity;
    private OrderType orderType;
}
