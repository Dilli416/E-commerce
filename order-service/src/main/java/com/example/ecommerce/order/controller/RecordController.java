package com.example.ecommerce.order.controller;
import com.example.ecommerce.order.entity.PurchaseOrder;
import com.example.ecommerce.order.dto.CreateRequest;
import com.example.ecommerce.order.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class RecordController {
 private final RecordService service;
 public RecordController(RecordService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public PurchaseOrder create(@Valid @RequestBody CreateRequest request){return service.create(request);}
 @GetMapping public List<PurchaseOrder> findAll(){return service.findAll();}
 @GetMapping("/{id}") public PurchaseOrder findById(@PathVariable Long id){return service.findById(id);}
}
