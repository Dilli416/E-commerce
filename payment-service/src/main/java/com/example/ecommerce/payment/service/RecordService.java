package com.example.ecommerce.payment.service;
import com.example.ecommerce.payment.entity.Payment;
import com.example.ecommerce.payment.dto.CreateRequest;
import com.example.ecommerce.payment.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class RecordService {
 private final RecordRepository repository;
 public RecordService(RecordRepository repository){this.repository=repository;}
 public Payment create(CreateRequest request){return repository.save(new Payment(request.orderId(), request.amount()));}
 public List<Payment> findAll(){return repository.findAll();}
 public Payment findById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
}
