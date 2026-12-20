package com.lifelink.lifelink.config;

import com.lifelink.lifelink.entity.BloodInventory;
import com.lifelink.lifelink.entity.User;
import com.lifelink.lifelink.repository.BloodInventoryRepository;
import com.lifelink.lifelink.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {
    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    CommandLineRunner seedData(UserRepository users, BloodInventoryRepository inventory,
                               PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@lifelink.com")) {
                User admin = new User();
                admin.setName("LIFE-LINK Administrator");
                admin.setEmail("admin@lifelink.com");
                admin.setPassword(encoder.encode("Admin@12345"));
                admin.setRole("ADMIN");
                users.save(admin);
            }
            if (inventory.count() == 0) {
                String[] groups = {"A+","A-","B+","B-","AB+","AB-","O+","O-"};
                int[] units = {24,8,18,6,12,4,30,7};
                for (int i=0;i<groups.length;i++) {
                    BloodInventory item = new BloodInventory();
                    item.setBloodGroup(groups[i]); item.setUnits(units[i]); item.setLowStockLevel(10);
                    inventory.save(item);
                }
            }
        };
    }
}
