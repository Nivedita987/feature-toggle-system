package com.example.featuretoggle.controller;

// import com.example.featuretoggle.entity.FeatureFlag;
import com.example.featuretoggle.service.FeatureFlagService;
import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/feature")
// public class FeatureFlagController {

//     private final FeatureFlagService service;

//     public FeatureFlagController(FeatureFlagService service) {
//         this.service = service;
//     }

//     @GetMapping("/{key}")
//     public boolean isEnabled(@PathVariable String key) {
//         return service.isEnabled(key);
//     }

//     @GetMapping("/{key}/toggle")
//     public boolean toggle(
//             @PathVariable String key,
//             @RequestParam boolean enabled
//     ) {
//         return service.createOrUpdate(key, enabled).isEnabled();
//     }
// }

// @RestController
// public class FeatureFlagController {

//     private final FeatureFlagService featureFlagService;

//     public FeatureFlagController(FeatureFlagService featureFlagService) {
//         this.featureFlagService = featureFlagService;
//     }

//     @GetMapping("/feature/{key}/toggle")
//     @ResponseBody
//     public boolean toggle(
//             @PathVariable String key,
//             @RequestParam boolean enabled) {

//         featureFlagService.setFeature(key, enabled);
//         return enabled; // ✅ return the state
//     }
// }


//     // ✅ 2. TOGGLE feature ON / OFF (used by toggle switch)
//     @PostMapping("/feature/{key}/toggle")
//     public boolean toggleFeature(
//             @PathVariable String key,
//             @RequestParam boolean enabled) {

//         return featureFlagService.setFeature(key, enabled);
//     }
// }





@RestController
public class FeatureFlagController {

    private final FeatureFlagService featureFlagService;

    public FeatureFlagController(FeatureFlagService featureFlagService) {
        this.featureFlagService = featureFlagService;
    }

    // ✅ GET current feature state
    @GetMapping("/feature/{key}")
    public boolean getFeature(@PathVariable String key) {
        return featureFlagService.isEnabled(key);
    }

    // ✅ TOGGLE feature
    @GetMapping("/feature/{key}/toggle")
    public boolean toggle(
            @PathVariable String key,
            @RequestParam boolean enabled) {

        featureFlagService.setFeature(key, enabled);
        return enabled;
    }
}

