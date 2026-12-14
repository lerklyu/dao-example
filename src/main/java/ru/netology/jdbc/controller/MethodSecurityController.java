package ru.netology.jdbc.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secure")
public class MethodSecurityController {

    // 1. Только для пользователей с ролью READ (@Secured требует префикс ROLE_)
    @Secured("ROLE_READ")
    @GetMapping("/read")
    public String readOnly() {
        return "Доступ разрешён: у вас есть роль READ";
    }

    // 2. Только для пользователей с ролью WRITE (@RolesAllowed подставляет ROLE_ сам)
    @RolesAllowed("WRITE")
    @GetMapping("/write")
    public String writeOnly() {
        return "Доступ разрешён: у вас есть роль WRITE";
    }

    // 3. Для пользователей с ролью WRITE или DELETE (SpEL в @PreAuthorize)
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    @GetMapping("/write-or-delete")
    public String writeOrDelete() {
        return "Доступ разрешён: у вас есть роль WRITE или DELETE";
    }

    // 4. Только если query-параметр username совпадает с именем текущего пользователя
    @PreAuthorize("#username == authentication.name")
    @GetMapping("/profile")
    public String getProfile(@RequestParam("username") String username) {
        return "Профиль пользователя: " + username;
    }
}