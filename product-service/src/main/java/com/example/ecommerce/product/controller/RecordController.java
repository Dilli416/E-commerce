package com.example.ecommerce.product.controller;
import com.example.ecommerce.product.entity.Product;
import com.example.ecommerce.product.dto.CreateRequest;
import com.example.ecommerce.product.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController
@RequestMapping("/api/products")
public class RecordController {
 private final RecordService service;
 public RecordController(RecordService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody CreateRequest request){return service.create(request);}
 @GetMapping public List<Product> findAll(){return service.findAll();}
 @GetMapping("/{id}") public Product findById(@PathVariable Long id){return service.findById(id);}
}
