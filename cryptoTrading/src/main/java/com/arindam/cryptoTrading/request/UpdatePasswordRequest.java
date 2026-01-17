package com.arindam.cryptoTrading.request;

import com.arindam.cryptoTrading.domain.VerificationType;
import lombok.Data;

@Data
public class UpdatePasswordRequest {
    private String sendTo;
    private VerificationType verificationType;
}
