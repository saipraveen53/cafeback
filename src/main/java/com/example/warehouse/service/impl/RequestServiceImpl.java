package com.example.warehouse.service.impl;

import com.example.warehouse.dto.ItemRequestDto;
import com.example.warehouse.entity.ItemRequest;
import com.example.warehouse.entity.User;
import com.example.warehouse.repository.CafeProductRepository;
import com.example.warehouse.repository.ItemRequestRepository;
import com.example.warehouse.repository.UserRepository;
import com.example.warehouse.service.NotificationService;
import com.example.warehouse.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RequestServiceImpl implements RequestService {

    @Autowired private ItemRequestRepository requestRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private NotificationService notificationService;
    @Autowired private CafeProductRepository cafeProductRepository; // కొత్తగా యాడ్ చేసాం

    @Override
    @Transactional
    public ItemRequest sendRequest(ItemRequestDto requestDto, String username) {
        // 1. User ని తెచ్చుకోవడం
        User sender = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        // 2. [NEW LOGIC] ఆ ఐటమ్ అసలు వారి ఔట్‌లెట్ మెనూలో ఉందో లేదో చెక్ చేయడం
        boolean productExists = cafeProductRepository.existsByNameAndOutletName(
                requestDto.getItemName(), 
                sender.getOutletName()
        );

        if (!productExists) {
            throw new RuntimeException("Error: Product '" + requestDto.getItemName() + 
                                     "' is NOT available in your outlet (" + sender.getOutletName() + "). Please add it first.");
        }

        // 3. ఉంటేనే రిక్వెస్ట్ క్రియేట్ చేయడం
        ItemRequest request = new ItemRequest();
        request.setItemName(requestDto.getItemName());
        request.setQuantity(requestDto.getQuantity());
        request.setRequester(sender);
        request.setStatus("PENDING");
        request.setRequestTime(LocalDateTime.now());
        
        return requestRepository.save(request);
    }

    @Override
    @Transactional
    public ItemRequest updateStatus(Long requestId, String status) {
        ItemRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found with ID: " + requestId));
        
        request.setStatus(status);
        ItemRequest updatedRequest = requestRepository.save(request);

        String msg = "Your request for " + request.getItemName() + " has been " + status;
        if (request.getRequester() != null) {
            notificationService.sendNotification(request.getRequester().getId(), msg);
        }
        
        return updatedRequest;
    }

    @Override
    public List<ItemRequest> getAllRequests() {
        return requestRepository.findAll();
    }
}