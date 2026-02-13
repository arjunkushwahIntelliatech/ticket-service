package com.arjun.ticket_service.model.dto;

import com.arjun.ticket_service.model.enums.ShowTime;
import com.arjun.ticket_service.model.enums.Status;
import com.arjun.ticket_service.model.enums.TheaterName;
import lombok.Data;
import lombok.NonNull;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class TicketRequestDto {

   // private Integer userId;
    @NonNull
    private String movieName;
    @NonNull
    private ShowTime showTime;
    @NonNull
    private Integer seatNumber;
    @NonNull
    private TheaterName theaterName;

}
