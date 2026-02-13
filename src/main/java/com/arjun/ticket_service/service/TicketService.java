package com.arjun.ticket_service.service;

import com.arjun.ticket_service.model.dto.TicketRequestDto;
import com.arjun.ticket_service.model.dto.TicketResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TicketService {

    ResponseEntity<TicketResponseDto> create(Integer id, TicketRequestDto ticketRequestDto);
    ResponseEntity<TicketResponseDto> update(TicketRequestDto ticketRequestDto , Integer userId,Integer ticketId);
    ResponseEntity<String> delete(Integer userId,Integer ticketId);
    ResponseEntity<TicketResponseDto> get(Integer id);
    ResponseEntity<List<TicketResponseDto>> getAll();
}
