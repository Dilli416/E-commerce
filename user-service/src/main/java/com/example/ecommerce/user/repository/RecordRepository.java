package com.example.ecommerce.user.repository;
import com.example.ecommerce.user.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RecordRepository extends JpaRepository<UserProfile,Long> {}
