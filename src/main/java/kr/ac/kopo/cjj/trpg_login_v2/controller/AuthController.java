package kr.ac.kopo.cjj.trpg_login_v2.controller;

import kr.ac.kopo.cjj.trpg_login_v2.service.MailService;
import kr.ac.kopo.cjj.trpg_login_v2.service.UserService;
import kr.ac.kopo.cjj.trpg_login_v2.service.VerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final VerificationService verificationService;
    private final MailService mailService;

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String email,
                           Model model) {
        try {
            userService.register(username, password, email);
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("error", "가입 실패: " + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/change-password")
    public String changePasswordForm() { return "change-password"; }

    @GetMapping("/forgot")
    public String forgotForm() { return "forgot"; }

    @PostMapping("/forgot")
    public String sendVerificationCode(@RequestParam String email, Model model) {
        userService.findByEmail(email).ifPresent(u -> {
            String code = verificationService.issueCode(email, 10).getCode();
            mailService.send(email, "비밀번호 재설정 인증코드", "인증코드: " + code);
        });
        model.addAttribute("email", email);
        return "verify";
    }

    @PostMapping("/verify")
    public String verifyCode(@RequestParam String email, @RequestParam String code, Model model) {
        if(verificationService.verifyAndConsume(email, code)) {
            model.addAttribute("email", email);
            return "reset-password";
        } else {
            model.addAttribute("error", "인증 실패");
            model.addAttribute("email", email);
            return "verify";
        }
    }
}
