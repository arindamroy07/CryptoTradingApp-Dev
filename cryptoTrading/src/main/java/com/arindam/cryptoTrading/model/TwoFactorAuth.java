package com.arindam.cryptoTrading.model;

import com.arindam.cryptoTrading.domain.VerificationType;
import lombok.Data;

@Data
public class TwoFactorAuth {
    private boolean isEnabled = false;
    private VerificationType sendTo;
}
