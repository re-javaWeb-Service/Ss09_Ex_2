package com.re.exercise_02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    // Khởi tạo Logger (Hoặc dùng @Slf4j nếu dự án có Lombok)
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void checkDiscountCode(String userId, String code) {
        if (code.equals("VIP")) {
            // Nghiệp vụ thành công
            logger.info("Áp dụng thành công cho user: {}", userId);

        } else if (code.equals("EXPIRED")) {
            // Lỗi do người dùng nhập mã hết hạn (Không phải lỗi hệ thống)
            logger.warn("Mã giảm giá đã hết hạn: {}", code);

        } else {
            // Lỗi chết Database/Logic hệ thống
            logger.error("Lỗi mất kết nối DB khi check mã: {}", code);

        }
    }
}
