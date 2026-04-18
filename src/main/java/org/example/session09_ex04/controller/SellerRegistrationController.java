package org.example.session09_ex04.controller;

import org.example.session09_ex04.model.SellerRegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("sellerForm")
public class SellerRegistrationController {

    @GetMapping("/register/step1")
    public String showStep1(Model model) {
        if (!model.containsAttribute("sellerForm")) {
            model.addAttribute("sellerForm", new SellerRegistrationForm());
        }
        return "register-step1";
    }

    @PostMapping("/register/step1")
    public String processStep1(@ModelAttribute("sellerForm") SellerRegistrationForm form) {
        return "redirect:/register/step2";
    }

    @GetMapping("/register/step2")
    public String showStep2(@ModelAttribute("sellerForm") SellerRegistrationForm form) {
        return "register-step2";
    }

    @PostMapping("/register/step2")
    public String processStep2(@ModelAttribute("sellerForm") SellerRegistrationForm form) {
        return "redirect:/register/step3";
    }

    @GetMapping("/register/step3")
    public String showStep3(@ModelAttribute("sellerForm") SellerRegistrationForm form, Model model) {
        model.addAttribute("form", form);
        return "register-step3";
    }

    @PostMapping("/register/step3")
    public String completeRegistration(
            @ModelAttribute("sellerForm") SellerRegistrationForm form,
            SessionStatus sessionStatus) {

        sessionStatus.setComplete();

        return "redirect:/register/success";
    }

    @PostMapping("/register/cancel")
    public String cancel(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "redirect:/";
    }
}
