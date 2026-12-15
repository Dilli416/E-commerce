package com.example.ecommerce.product.service;
import com.example.ecommerce.product.entity.Product;
import com.example.ecommerce.product.dto.CreateRequest;
import com.example.ecommerce.product.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class RecordService {
 private final RecordRepository repository;
 public RecordService(RecordRepository repository){this.repository=repository;}
 public Product create(CreateRequest request){return repository.save(new Product(request.name(), request.price(), request.stock()));}
 public List<Product> findAll(){return repository.findAll();}
 public Product findById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
}
