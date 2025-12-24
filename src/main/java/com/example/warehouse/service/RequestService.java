package com.example.warehouse.service;

import com.example.warehouse.dto.ItemRequestDto;
import com.example.warehouse.entity.ItemRequest;
import java.util.List;

public interface RequestService {
    ItemRequest sendRequest(ItemRequestDto requestDto, String username);
    ItemRequest updateStatus(Long requestId, String status);
    List<ItemRequest> getAllRequests();
}