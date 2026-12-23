package com.demo.mydemo.Application.Service;

import com.demo.mydemo.Infrastructure.repository.interfaces.*;
import com.demo.mydemo.domain.entitties.Category;
import com.demo.mydemo.domain.entitties.Products;
import com.demo.mydemo.domain.entitties.User;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@AllArgsConstructor
@Component
public class Service {
    private IUserRepository userRepository;
    private IProfileRepository profileRepository;
    private IAddressRepository addressRepository;
    private IProductRepository productRepository;
    private ICategoryRepository categoryRepository;

    public void AddUser(){
        var user = User.builder()
                .name("Joshua")
                .password("1234")
                .email("joshua@123")
                .build();

        userRepository.save(user);
    }

    public void showUsers() {
        var allUsers = userRepository.findById(1L).orElseThrow();
        System.out.println(allUsers);
    }

    public void ShowProfile(){
        var profile = profileRepository.findById(1L).orElseThrow();
        System.out.println(profile.getBio());
    }

    public void GetAddress(){
        var Address = addressRepository.findById(6L).orElseThrow();
        System.out.println(Address.getCity());
    }

    public void DeleteUser(){
        userRepository.deleteById(1L);
    }

    @Transactional
    public void ManageProducts(){
        var category = categoryRepository.findById(1).orElseThrow();

        var products =  Products.builder()
                .name("Product 3")
                .price(BigDecimal.valueOf(79.99))
                .category(category)
                .build();

        productRepository.save(products);
    }

    // @Transactional
    // public void MannageUserProfile(){
    //     var user = userRepository.findById(2L).orElseThrow();
    //     var products = productRepository.findAll();
    //     products.forEach(user::FavProducts);
    //     userRepository.save(user);

    // }

    @Transactional
    public void GetProducts(){
        var products = productRepository.findByNameContainingIgnoreCase("Product");
        products.forEach(System.out::println);
        //System.out.println(products);
    }

    @Transactional
    public void GetProducts2(){
        var products = productRepository.findProducts(new BigDecimal (80.00), new BigDecimal (100.00));
        System.out.println(products);
    }
}
