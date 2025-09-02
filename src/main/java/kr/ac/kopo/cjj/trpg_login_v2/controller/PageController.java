package kr.ac.kopo.cjj.trpg_login_v2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/main")
    public String main() {
        return "main";
    }

    // 이제 PageController에서는 인증 관련 URL 제거
}
