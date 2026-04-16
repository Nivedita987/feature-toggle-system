package com.example.featuretoggle.controller;

// import com.example.featuretoggle.repository.FeatureFlagRepository;
import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// @Controller
// public class AdminController {

//     private final FeatureFlagRepository repository;

//     public AdminController(FeatureFlagRepository repository) {
//         this.repository = repository;
//     }

//     @GetMapping("/admin/features")
//     public String featurePage(Model model) {
//         model.addAttribute("features", repository.findAll());
//         return "features";
//     }
// }
@Controller
public class AdminController {

    /**
     * Default landing page for the app.
     *
     * If a user visits `/` they will be redirected to the UI for feature flags.
     */
    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/admin";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "features";
    }
}
