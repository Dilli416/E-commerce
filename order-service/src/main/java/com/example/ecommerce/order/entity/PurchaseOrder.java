package com.example.ecommerce.order.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="orders")
public class PurchaseOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long userId;
 @Column(nullable=false) private Long productId;
 @Column(nullable=false) private Integer quantity;
 @Column(nullable=false) private String status = "PENDING";
 protected PurchaseOrder() {}
 public PurchaseOrder(Long userId, Long productId, Integer quantity) { this.userId=userId; this.productId=productId; this.quantity=quantity; }
 public Long getId(){return id;}
 public Long getUserId(){return userId;}
 public Long getProductId(){return productId;}
 public Integer getQuantity(){return quantity;}
 public String getStatus(){return status;}
}
