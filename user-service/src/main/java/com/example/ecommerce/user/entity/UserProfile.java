package com.example.ecommerce.user.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="users")
public class UserProfile {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String email;

 protected UserProfile() {}
 public UserProfile(String name, String email) { this.name=name; this.email=email; }
 public Long getId(){return id;}
 public String getName(){return name;}
 public String getEmail(){return email;}

}
