package com.example.b5.aspect;

import com.example.b5.exception.HighRiskException;
import com.example.b5.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {

    @Before("execution(* com.example.b5.service.TransactionService.performTransaction(..))")
    public void monitorTransaction(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        String walletAddress = (String) args[0];
        double amount = (double) args[1];

        System.out.println("AUDIT LOG: Đang giám sát giao dịch gửi " + amount + " đến ví " + walletAddress);

        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền giao dịch phải lớn hơn 0");
        }

        if (walletAddress == null || walletAddress.trim().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví không hợp lệ (phải từ 5 ký tự trở lên)");
        }

        if (amount > 10000) {
            throw new HighRiskException("Giao dịch rủi ro cao: Vượt quá 10,000 USD. Yêu cầu duyệt thủ công");
        }
    }
}