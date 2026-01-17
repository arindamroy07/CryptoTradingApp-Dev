package com.arindam.cryptoTrading.repository;

import com.arindam.cryptoTrading.model.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails, Long> {
    PaymentDetails getPaymentDetailsByUserId(Long userId);
}
