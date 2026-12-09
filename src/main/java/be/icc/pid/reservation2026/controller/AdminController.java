package be.icc.pid.reservation2026.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.access.prepost.PreAuthorize;

/**
 * Contrôleur permettant l'accès au back-office.
 *
 * La partie concernant le back-office dans le Roadmap
 * étant basée sur Django, une adaptation a été réalisée
 * pour assurer sa compatibilité avec Spring Boot,
 * Thymeleaf et Spring Security.
 *
 * L'accès à cette partie de l'application est réservé
 * aux utilisateurs ayant le rôle ADMIN.
 *
 * Date : 09/12/2026
 */

@Controller
public class AdminController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String index() {
        return "admin/index";
    }
}