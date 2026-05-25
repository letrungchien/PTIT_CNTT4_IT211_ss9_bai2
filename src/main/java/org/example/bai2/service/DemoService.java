package org.example.bai2.service;

public class DemoService {

    public void applyDiscount(String userId, String code) {

        if (code.equals("VIP")) {

            logger.info("Áp dụng thành công cho user: {}", userId);

        } else if (code.equals("EXPIRED")) {

            logger.warn("Mã giảm giá đã hết hạn: {}", code);

        } else {

            logger.error("Lỗi mất kết nối DB khi check mã: {}", code);

        }
    }
}
