package com.example.demo.controller;

import com.example.demo.dto.ClientDto;
import com.example.demo.dto.PriorityClientDto;
import com.example.demo.service.RMDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/rms/me")
public class RMDashboardController {
    @Autowired
    private RMDashboardService rmDashboardService;

    @GetMapping("/priority-clients")
    public ResponseEntity<List<PriorityClientDto>> getPriorityClients() {
        // NOTE: In a real app, get rmId from Spring Security context
        Integer currentRmId = 1;
        List<PriorityClientDto> priorityClients = rmDashboardService.getPriorityClients(currentRmId);
        return ResponseEntity.ok(priorityClients);
    }

    @GetMapping("/clients")
    public ResponseEntity<List<ClientDto>> getAllClients() {
        // Placeholder RM ID
        Integer currentRmId = 1;
        List<ClientDto> clients = rmDashboardService.getAllClients(currentRmId);
        return ResponseEntity.ok(clients);
    }
}