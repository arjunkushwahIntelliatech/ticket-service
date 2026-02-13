package com.arjun.ticket_service.service.impl;

import com.arjun.ticket_service.dao.TicketRepository;
import com.arjun.ticket_service.feign.TicketInterface;
import com.arjun.ticket_service.model.dto.TicketRequestDto;
import com.arjun.ticket_service.model.dto.TicketResponseDto;
import com.arjun.ticket_service.model.entity.Ticket;
import com.arjun.ticket_service.model.enums.Status;
import com.arjun.ticket_service.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService {
    @Autowired
    TicketRepository ticketRepository;
    @Autowired
    TicketInterface ticketInterface;

    @Override
    public ResponseEntity<TicketResponseDto> create(Integer id, TicketRequestDto t) {
        Boolean flag = ticketInterface.isExists(id).getBody();
        if(Boolean.TRUE.equals(flag)){


            Ticket ticket = new Ticket();
            ticket.setUserId(id);
            ticket.setMovieName(t.getMovieName());
            ticket.setSeatNumber(t.getSeatNumber());
            ticket.setShowTime(t.getShowTime());
            ticket.setStatus(Status.PENDING);
            ticket.setDateTime(LocalDateTime.now());
            ticketRepository.save(ticket);

            TicketResponseDto response = ticketToResponse(ticket);

            return new ResponseEntity<>(response , HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public ResponseEntity<TicketResponseDto> update(TicketRequestDto ticketRequestDto, Integer userId, Integer ticketId) {
        Boolean flag = ticketInterface.isExists(userId).getBody();
        if(Boolean.TRUE.equals(flag)) {
            Optional<Ticket> ticketOptional = ticketRepository.findById(ticketId);
            if (ticketOptional.isPresent()) {
                Ticket ticket = ticketOptional.get();
                //ticket.setUserId(userId);
                ticket.setMovieName(ticketRequestDto.getMovieName());
                ticket.setShowTime(ticketRequestDto.getShowTime());
                ticket.setSeatNumber(ticketRequestDto.getSeatNumber());
                ticket.setStatus(Status.PENDING);
                ticket.setDateTime(LocalDateTime.now());
                ticketRepository.save(ticket);

                return new ResponseEntity<>(ticketToResponse(ticket), HttpStatus.OK);

            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



    @Override
    public ResponseEntity<String> delete(Integer userId, Integer ticketId) {
        Boolean flag = ticketInterface.isExists(userId).getBody();
        if(Boolean.TRUE.equals(flag)) {
            Optional<Ticket> ticketOptional = ticketRepository.findById(ticketId);
            if (ticketOptional.isPresent()) {
                Ticket ticket = ticketOptional.get();
                ticketRepository.delete(ticket);
                return new ResponseEntity<>("deleted", HttpStatus.NO_CONTENT);
            }
            else
            {
                return new ResponseEntity<>("ticket not found with these id", HttpStatus.NOT_FOUND);
            }
        }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<TicketResponseDto> get(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<List<TicketResponseDto>> getAll() {
        List<Ticket> ticketList = ticketRepository.findAll();
        List<TicketResponseDto> ticketResponseDtoList = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            TicketResponseDto ticketResponseDto = ticketToResponse(ticket);
            ticketResponseDtoList.add(ticketResponseDto);
        }
        return new ResponseEntity<>(ticketResponseDtoList, HttpStatus.OK);
    }

    public static TicketResponseDto ticketToResponse(Ticket t)
    {
        TicketResponseDto ticketResponseDto = new TicketResponseDto();
        ticketResponseDto.setTicketId(t.getId());
        ticketResponseDto.setUserId(t.getUserId());
        ticketResponseDto.setMovieName(t.getMovieName());
        ticketResponseDto.setSeatNumber(t.getSeatNumber());
        ticketResponseDto.setStatus(t.getStatus());
        ticketResponseDto.setTheaterName(t.getTheaterName())    ;
        ticketResponseDto.setShowTime(t.getShowTime());

        return ticketResponseDto;
    }
}
