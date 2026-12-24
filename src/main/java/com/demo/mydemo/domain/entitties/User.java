package com.demo.mydemo.domain.entitties;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@Builder
@Entity
@ToString(exclude = {"addresses", "tags", "products"})
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users",schema = "store")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "name")
    private String name;

    @Column(nullable = false, name = "email")
    private String email;

    @Column(nullable = false, name = "password")
    private String password;

    @OneToOne(mappedBy = "user", cascade =  CascadeType.REMOVE)
    private Profile profile;

    @OneToMany(mappedBy = "user",  cascade =  {CascadeType.REMOVE, CascadeType.PERSIST})
    @Builder.Default
    private List<Address> addresses = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "user_tags",
            schema = "store",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<Tags>  tags = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "wishlist",
            schema = "store",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Products>  products= new HashSet<>();

    
}

