package com.arindam.cryptoTrading.controller;

import com.arindam.cryptoTrading.service.EmailService;
import com.arindam.cryptoTrading.service.UserService;
import com.arindam.cryptoTrading.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VerificationController {
    private final VerificationService verificationService;

    private final UserService userService;

    @Autowired
    public VerificationController(VerificationService verificationService, UserService userService) {
        this.verificationService = verificationService;
        this.userService = userService;
    }
}
