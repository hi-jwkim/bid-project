package dexcore.security.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@Slf4j
@RequestMapping("/security")
public class SecurityController {

    @GetMapping("/sel.do")
    public boolean validUserInfo() {
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication()).isPresent();
    }
}
