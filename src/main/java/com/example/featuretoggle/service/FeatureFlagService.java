package com.example.featuretoggle.service;

import com.example.featuretoggle.entity.FeatureFlag;
import com.example.featuretoggle.repository.FeatureFlagRepository;
import org.springframework.stereotype.Service;

// @Service
// public class FeatureFlagService {

//     private final FeatureFlagRepository repository;

//     public FeatureFlagService(FeatureFlagRepository repository) {
//         this.repository = repository;
//     }

//     public boolean isEnabled(String key) {
//         return repository
//                 .findByFeatureKey(key)
//                 .map(FeatureFlag::isEnabled)
//                 .orElse(false);
//     }

//     public FeatureFlag createOrUpdate(String key, boolean enabled) {
//         FeatureFlag flag = repository
//                 .findByFeatureKey(key)
//                 .orElse(new FeatureFlag());

//         flag.setFeatureKey(key);
//         flag.setEnabled(enabled);

//         return repository.save(flag);
//     }
// }
@Service
public class FeatureFlagService {

    private final FeatureFlagRepository repository;

    public FeatureFlagService(FeatureFlagRepository repository) {
        this.repository = repository;
    }

    public boolean isEnabled(String featureKey) {
        return repository.findByFeatureKey(featureKey)
                .map(FeatureFlag::isEnabled)
                .orElse(false);
    }

    public FeatureFlag toggle(String featureKey, boolean enabled) {
        FeatureFlag flag = repository.findByFeatureKey(featureKey)
                .orElseGet(() -> {
                    FeatureFlag f = new FeatureFlag();
                    f.setFeatureKey(featureKey);
                    return f;
                });

        flag.setEnabled(enabled);
        return repository.save(flag);
    }

    public Iterable<FeatureFlag> getAll() {
        return repository.findAll();
    }
    public void setFeature(String key, boolean enabled) {
    FeatureFlag flag = repository.findByFeatureKey(key)
            .orElseGet(() -> {
                FeatureFlag f = new FeatureFlag();
                f.setFeatureKey(key);
                return f;
            });

    flag.setEnabled(enabled);
    repository.save(flag);
}

    
}
