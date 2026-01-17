package com.arindam.cryptoTrading.service;

import com.arindam.cryptoTrading.domain.VerificationType;
import com.arindam.cryptoTrading.model.User;
import com.arindam.cryptoTrading.model.VerificationCode;
import com.arindam.cryptoTrading.repository.VerificationRepository;
import com.arindam.cryptoTrading.utils.OtpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VerificationService {
    @Autowired
    private VerificationRepository verificationRepository;

    public VerificationCode sendVerificationOTP(User user, VerificationType verificationType) {
        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(OtpUtils.generateOTP());
        verificationCode.setUser(user);
        verificationCode.setVerificationType(verificationType);
        return verificationRepository.save(verificationCode);
    }

    public VerificationCode findUsersVerification(User user) throws Exception {
        return verificationRepository.findByUserId(user.getId());
    }

    public Boolean VerifyOtp(String opt, VerificationCode verificationCode) {
        return opt.equals(verificationCode.getOtp());
    }

    public void deleteVerification(VerificationCode verificationCode) {
        verificationRepository.delete(verificationCode);
    }
}
