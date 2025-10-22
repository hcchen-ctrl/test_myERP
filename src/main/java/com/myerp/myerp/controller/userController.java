package com.myerp.myerp.controller;

import com.myerp.myerp.dto.userRegistrationDto;
import com.myerp.myerp.entity.userEntity;
import com.myerp.myerp.service.userService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api/user")
public class userController {
    @Autowired
    private userService userService;

    //顯示註冊保單
    @GetMapping("/subscribe")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new userRegistrationDto());
        return "subscribe";
    }
    // 處理註冊請求
    @PostMapping("/subscribe")
    public String registerUser(@Valid @ModelAttribute("user") userRegistrationDto registrationDto,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        System.out.println(">>> 已進入 registerUser()");
        System.out.println("email = " + registrationDto.getEmail());
        System.out.println("username = " + registrationDto.getUsername());
        System.out.println("password = " + registrationDto.getPassword());
        System.out.println("confirmPassword = " + registrationDto.getConfirmPassword());

        // 檢查驗證錯誤
        if (result.hasErrors()) {
            return "subscribe";
        }

        // 檢查密碼是否匹配
        if (!userService.passwordsMatch(registrationDto.getPassword(),
                registrationDto.getConfirmPassword())) {
            model.addAttribute("passwordError", "密碼和確認密碼不一致");
            return "subscribe";
        }

        // 檢查 email 是否已存在
        if (userService.emailExists(registrationDto.getEmail())) {
            model.addAttribute("emailError", "此電子郵件已被註冊");
            return "subscribe";
        }

        // 檢查 username 是否已存在
        if (userService.usernameExists(registrationDto.getUsername())) {
            model.addAttribute("usernameError", "此用戶名已被使用");
            return "subscribe";
        }

        // 註冊用戶
        try {
            userEntity savedUser = userService.registerUser(registrationDto);
            redirectAttributes.addFlashAttribute("successMessage",
                    "註冊成功！歡迎加入，" + savedUser.getUsername() + "!");
            return "redirect:/api/user/subscribe";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "註冊失敗，請稍後再試");
            return "subscribe";
        }
    }

//    // 顯示註冊成功頁面
//    @GetMapping("/success")
//    public String showSuccessPage() {
//        return "success";
//    }


    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new userEntity());
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model, HttpSession session){
        boolean success = userService.login(email,password);

        if(success){
            //儲存session
            session.setAttribute("loggedInUser", email); // 儲存登入的 email
            return "redirect:/api/user/home";
        }else {
            return "redirect:/api/user/login";
        }
    }

    //登入後首頁
    @GetMapping("/home")
    public String home(Model model,HttpSession session) {
        String email = (String) session.getAttribute("loggedInUser");
        if (email == null) {
            return "redirect:/api/user/login";
        }
        model.addAttribute("email", email); // 將 email 放到 Thymeleaf 畫面

        return "home";
    }

    //登出
    @PostMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();//清除session
        return "redirect:/api/user/login";
    }
}
