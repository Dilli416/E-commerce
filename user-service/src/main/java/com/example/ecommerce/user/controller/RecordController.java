package com.example.ecommerce.user.controller;
import com.example.ecommerce.user.entity.UserProfile;
import com.example.ecommerce.user.dto.CreateRequest;
import com.example.ecommerce.user.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController
@RequestMapping("/api/users")
public class RecordController {
 private final RecordService service;
 public RecordController(RecordService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public UserProfile create(@Valid @RequestBody CreateRequest request){return service.create(request);}
 @GetMapping public List<UserProfile> findAll(){return service.findAll();}
 @GetMapping("/{id}") public UserProfile findById(@PathVariable Long id){return service.findById(id);}
}
