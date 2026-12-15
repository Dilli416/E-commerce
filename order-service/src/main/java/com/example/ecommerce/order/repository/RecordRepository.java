package com.example.ecommerce.order.repository;
import com.example.ecommerce.order.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RecordRepository extends JpaRepository<PurchaseOrder,Long> {}
