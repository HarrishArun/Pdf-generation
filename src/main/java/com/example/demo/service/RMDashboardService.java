package com.example.demo.service;

import com.example.demo.dto.ClientDto;
import com.example.demo.dto.PriorityClientDto;
import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RMDashboardService {
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private ClientRepository clientRepository;

    public List<PriorityClientDto> getPriorityClients(Integer rmId) {
        return eventRepository.findPriorityEventsByRmId(rmId).stream()
                .map(event -> new PriorityClientDto(
                        event.getClient().getName(),
                        event.getClient().getAccountNumber(),
                        event.getEventDescription(),
                        event.getEventType(),
                        event.getEventDate()
                ))
                .collect(Collectors.toList());
    }

    public List<ClientDto> getAllClients(Integer rmId) {
        return clientRepository.findAllClientsByRmId(rmId).stream()
                .map(client -> new ClientDto(
                        client.getClientId(),
                        client.getName(),
                        client.getAccountNumber()
                ))
                .collect(Collectors.toList());
    }
}