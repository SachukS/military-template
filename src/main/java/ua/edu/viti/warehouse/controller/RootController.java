package ua.edu.viti.warehouse.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@Slf4j
public class RootController {

    @GetMapping("/")
    public RedirectView redirectToSwagger() {
        log.info("Redirecting root request to Swagger UI");
        return new RedirectView("/swagger-ui.html", true);
    }
}
