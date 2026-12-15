package com.example.ecommerce.order.service;
import com.example.ecommerce.order.entity.PurchaseOrder;
import com.example.ecommerce.order.dto.CreateRequest;
import com.example.ecommerce.order.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class RecordService {
 private final RecordRepository repository;
 public RecordService(RecordRepository repository){this.repository=repository;}
 public PurchaseOrder create(CreateRequest request){return repository.save(new PurchaseOrder(request.userId(), request.productId(), request.quantity()));}
 public List<PurchaseOrder> findAll(){return repository.findAll();}
 public PurchaseOrder findById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
}
