package com.rikkeimall.controller;

import com.rikkeimall.dto.ShopRegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register-shop")
// 1. ĐÁNH DẤU LƯU OBJECT VÀO SESSION
@SessionAttributes("shopForm")
public class RegistrationController {
    @ModelAttribute("shopForm")
    public ShopRegistrationForm setupForm() {
        return new ShopRegistrationForm();
    }
    @GetMapping("/step1")
    public String showStep1() {
        return "register/step1"; // Trả về trang HTML bước 1
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("shopForm") ShopRegistrationForm form) {
        // Spring tự động lưu fullName, phoneNumber vào form đang nằm trong Session
        return "redirect:/register-shop/step2";
    }

    @GetMapping("/step2")
    public String showStep2() {
        return "register/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("shopForm") ShopRegistrationForm form) {
        // Bổ sung thêm shopName, shopAddress vào Object trong Session
        return "redirect:/register-shop/step3";
    }
    @GetMapping("/step3")
    public String showStep3(Model model, @ModelAttribute("shopForm") ShopRegistrationForm form) {
        // Gửi toàn bộ thông tin ra View để người dùng xác nhận lại lần cuối
        model.addAttribute("finalData", form);
        return "register/step3";
    }

    @PostMapping("/finish")
    public String finishRegistration(
            @ModelAttribute("shopForm") ShopRegistrationForm form,
            SessionStatus status) {

        // 1. Thực hiện logic lưu xuống Database
        System.out.println("Đã lưu gian hàng: " + form.getShopName() + " vào Database!");

        // 2. CHỐT CHẶN CHỐNG TRÀN RAM (QUAN TRỌNG NHẤT)
        status.setComplete();

        return "register/success"; // Chuyển sang trang thông báo thành công
    }
}