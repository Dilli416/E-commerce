package com.example.ecommerce.payment.controller;
import com.example.ecommerce.payment.entity.Payment;
import com.example.ecommerce.payment.dto.CreateRequest;
import com.example.ecommerce.payment.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController
@RequestMapping("/api/payments")
public class RecordController {
 private final RecordService service;
 public RecordController(RecordService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Payment create(@Valid @RequestBody CreateRequest request){return service.create(request);}
 @GetMapping public List<Payment> findAll(){return service.findAll();}
 @GetMapping("/{id}") public Payment findById(@PathVariable Long id){return service.findById(id);}
}
