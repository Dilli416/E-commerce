package com.example.ecommerce.user.service;
import com.example.ecommerce.user.entity.UserProfile;
import com.example.ecommerce.user.dto.CreateRequest;
import com.example.ecommerce.user.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class RecordService {
 private final RecordRepository repository;
 public RecordService(RecordRepository repository){this.repository=repository;}
 public UserProfile create(CreateRequest request){return repository.save(new UserProfile(request.name(), request.email()));}
 public List<UserProfile> findAll(){return repository.findAll();}
 public UserProfile findById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
}
