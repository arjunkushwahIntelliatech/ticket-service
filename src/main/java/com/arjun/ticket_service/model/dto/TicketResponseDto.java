package com.arjun.ticket_service.model.dto;

import com.arjun.ticket_service.model.enums.ShowTime;
import com.arjun.ticket_service.model.enums.Status;
import com.arjun.ticket_service.model.enums.TheaterName;
import lombok.Data;

@Data
public class TicketResponseDto {

    private Integer ticketId;

    private Integer userId;

    private String movieName;

    private ShowTime showTime;
    private Integer seatNumber;
    private TheaterName theaterName;

    private Status status;


}
