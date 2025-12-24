package com.example.warehouse.controller;

import com.example.warehouse.dto.ItemRequestDto;
import com.example.warehouse.entity.ItemRequest;
import com.example.warehouse.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    @Autowired private RequestService requestService;

    // Cafe Worker or Cafe Manager sends request
    @PostMapping("/send")
    public ResponseEntity<?> sendRequest(@RequestBody ItemRequestDto requestDto, Principal principal) {
        requestService.sendRequest(requestDto, principal.getName());
        return ResponseEntity.ok("Request Sent Successfully");
    }

    // Warehouse Manager updates status (ACCEPTED/REJECTED)
    @PutMapping("/{requestId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long requestId, @RequestParam String status) {
        requestService.updateStatus(requestId, status);
        return ResponseEntity.ok("Request status updated to " + status);
    }
    
    @GetMapping
    public List<ItemRequest> getAllRequests() {
        return requestService.getAllRequests();
    }
}