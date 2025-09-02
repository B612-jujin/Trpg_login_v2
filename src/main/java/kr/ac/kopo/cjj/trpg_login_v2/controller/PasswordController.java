package kr.ac.kopo.cjj.trpg_login_v2.controller;

import kr.ac.kopo.cjj.trpg_login_v2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class PasswordController {
    private final UserService userService;

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String username,
                                 @RequestParam String newPassword,
                                 Model model) {
        if(userService.changePasswordByUsername(username, newPassword)) {
            return "redirect:/main?changed";
        } else {
            model.addAttribute("error", "비밀번호 변경 실패");
            return "change-password";
        }
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String email,
                                @RequestParam String newPassword,
                                Model model) {
        if(userService.changePasswordByEmail(email, newPassword)) {
            return "redirect:/login?reset";
        } else {
            model.addAttribute("error", "비밀번호 재설정 실패");
            return "reset-password";
        }
    }
}
