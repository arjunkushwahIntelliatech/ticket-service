package com.arjun.ticket_service.controller;

import com.arjun.ticket_service.model.dto.TicketRequestDto;
import com.arjun.ticket_service.model.dto.TicketResponseDto;
import com.arjun.ticket_service.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/")
    public ResponseEntity<List<TicketResponseDto>> getAll()
    {
       return ticketService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDto> get(@PathVariable Integer id)
    {
        return ticketService.get(id);
    }

    @PostMapping("/create/{id}")
    public ResponseEntity<TicketResponseDto> create(@PathVariable Integer id, @RequestBody  TicketRequestDto ticketRequestDto)
    {
        return ticketService.create(id,ticketRequestDto);
    }

    @PutMapping("/update/{userId}/{ticketId}")
    public ResponseEntity<TicketResponseDto> update(@RequestBody TicketRequestDto userBody , @PathVariable Integer userId, @PathVariable Integer ticketId)
    {
        return ticketService.update(userBody,userId,ticketId);
    }

    @DeleteMapping("/delete/{userId}/{ticketId}")
    public ResponseEntity<String> delete(@PathVariable Integer userId,@PathVariable Integer ticketId)
    {
        return ticketService.delete(userId,ticketId);
    }

}
