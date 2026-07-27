package com.rewire.backend.controller.admin;

import com.rewire.backend.dto.AdminUserDto;
import com.rewire.backend.service.UserAdminService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Somente leitura por enquanto - so pra ver quem comprou.
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class UserAdminController {

    private final UserAdminService userAdminService;

    @GetMapping
    public List<AdminUserDto> list() {
        return userAdminService.listAll();
    }
}
