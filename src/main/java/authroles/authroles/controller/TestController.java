package authroles.authroles.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin(){
        return "admin access granted";
    }
    @GetMapping("/manager")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String manager() { return "Manager access"; }

    @GetMapping("/chef")
    @PreAuthorize("hasAnyRole('ADMIN','CHEF')")
    public String chef() { return "Chef access"; }

    @GetMapping("/employee")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','CHEF','EMPLOYEE')")
    public String employee() { return "Employee access"; }

}
