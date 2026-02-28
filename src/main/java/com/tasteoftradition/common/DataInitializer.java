package com.tasteoftradition.common;

import com.tasteoftradition.auth.*;
import com.tasteoftradition.catalog.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.*;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            RoleRepository roleRepository,
            CategoryRepository categoryRepository,
            UserRepository userRepository,
            SellerRepository sellerRepository,
            FoodRepository foodRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Initialize Roles
            Map<Role.RoleName, Role> roleMap = new HashMap<>();
            Arrays.stream(Role.RoleName.values()).forEach(roleName -> {
                Role role = roleRepository.findByName(roleName)
                        .orElseGet(() -> {
                            Role r = new Role();
                            r.setName(roleName);
                            return roleRepository.save(r);
                        });
                roleMap.put(roleName, role);
            });

            // 2. Initialize Categories
            Map<String, Category> catMap = new HashMap<>();
            
            List<String> traditions = Arrays.asList(
                "Traditional Snacks", "Regional Sweets", "South Indian", 
                "Gujarati", "Punjabi", "Rajasthani", "Bengali", "Mughlai"
            );
            traditions.forEach(name -> {
                Category c = categoryRepository.findByName(name)
                        .orElseGet(() -> {
                            Category cat = new Category();
                            cat.setName(name);
                            cat.setType(Category.CategoryType.TRADITION);
                            return categoryRepository.save(cat);
                        });
                catMap.put(name, c);
            });

            List<String> religions = Arrays.asList(
                "Religious Feast (Prasad & Bhoj)", "Festive Drinks", 
                "Jain Special", "Hindu Fasting (Upvas)", "Halal Certified"
            );
            religions.forEach(name -> {
                Category c = categoryRepository.findByName(name)
                        .orElseGet(() -> {
                            Category cat = new Category();
                            cat.setName(name);
                            cat.setType(Category.CategoryType.RELIGION);
                            return categoryRepository.save(cat);
                        });
                catMap.put(name, c);
            });

            // 3. Initialize Default Seller
            String sellerUsername = "masterchef";
            User sellerUser = userRepository.findByUsername(sellerUsername)
                    .orElseGet(() -> {
                        User u = new User();
                        u.setUsername(sellerUsername);
                        u.setEmail("chef@tradition.com");
                        u.setPassword(passwordEncoder.encode("chef123"));
                        u.setRoles(Collections.singleton(roleMap.get(Role.RoleName.ROLE_SELLER)));
                        return userRepository.save(u);
                    });

            Seller masterSeller = sellerRepository.findByUser(sellerUser)
                    .orElseGet(() -> {
                        Seller s = new Seller();
                        s.setUser(sellerUser);
                        s.setKitchenName("The Royal Kitchen");
                        s.setKitchenDescription("Authentic Flavors from every corner of India.");
                        s.setApproved(true);
                        return sellerRepository.save(s);
                    });

            // 3.5 Initialize Default Buyer
            String buyerUsername = "customer";
            userRepository.findByUsername(buyerUsername)
                    .orElseGet(() -> {
                        User u = new User();
                        u.setUsername(buyerUsername);
                        u.setEmail("buyer@tradition.com");
                        u.setPassword(passwordEncoder.encode("buyer123"));
                        u.setRoles(Collections.singleton(roleMap.get(Role.RoleName.ROLE_BUYER)));
                        return userRepository.save(u);
                    });

            // 4. Initialize Sample Food Items
            if (foodRepository.count() == 0) {
                createFood(foodRepository, catMap.get("Traditional Snacks"), masterSeller, "Samosa", 40.0, "Crispy fried pastry with savory potato filling.", Food.FoodType.VEG, "https://images.unsplash.com/photo-1601050633647-8f8f2f3503b1?w=500");
                createFood(foodRepository, catMap.get("Punjabi"), masterSeller, "Dal Makhani", 280.0, "Black lentils slow-cooked with butter and cream.", Food.FoodType.VEG, "https://images.unsplash.com/photo-1546833999-b9f581a1996d?w=500");
                createFood(foodRepository, catMap.get("South Indian"), masterSeller, "Masala Dosa", 120.0, "Crispy rice crepe with spiced potato mash.", Food.FoodType.VEG, "https://images.unsplash.com/photo-1589301760014-d929f3979dbc?w=500");
                createFood(foodRepository, catMap.get("Jain Special"), masterSeller, "Jain Pav Bhaji", 180.0, "Spiced mash without onion, garlic, or potato.", Food.FoodType.JAIN, "https://images.unsplash.com/photo-1626132646529-5006375bc9f1?w=500");
                createFood(foodRepository, catMap.get("Halal Certified"), masterSeller, "Chicken Biryani", 320.0, "Aromatic basmati rice with succulent Halal chicken.", Food.FoodType.HALAL, "https://images.unsplash.com/photo-1563379091339-03b21bc4a4f8?w=500");
            }
        };
    }

    private void createFood(FoodRepository repo, Category cat, Seller seller, String name, Double price, String desc, Food.FoodType type, String img) {
        Food f = new Food();
        f.setName(name);
        f.setPrice(price);
        f.setDescription(desc);
        f.setCategory(cat);
        f.setSeller(seller);
        f.setFoodType(type);
        f.setImageUrl(img);
        f.setQuantity(50);
        f.setAvailable(true);
        repo.save(f);
    }
}
