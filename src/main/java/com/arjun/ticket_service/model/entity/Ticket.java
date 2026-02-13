package com.arjun.ticket_service.model.entity;

import com.arjun.ticket_service.model.enums.ShowTime;
import com.arjun.ticket_service.model.enums.Status;
import com.arjun.ticket_service.model.enums.TheaterName;
import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ticket")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;
    private Integer userId;
    private String movieName;
    @Enumerated(EnumType.STRING)
    private ShowTime showTime= ShowTime.AFTERNOON_2_PM;
    private int seatNumber;
    @Enumerated(EnumType.STRING)
    private TheaterName theaterName=TheaterName.CINEPOLIS;
    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;
    private LocalDateTime dateTime;

    public Ticket() {
    }

    public Ticket(Integer id, Integer userId, String movieName, ShowTime showTime, int seatNumber, TheaterName theaterName, Status status, LocalDateTime dateTime) {
        this.id = id;
        this.userId = userId;
        this.movieName = movieName;
        this.showTime = showTime;
        this.seatNumber = seatNumber;
        this.theaterName = theaterName;
        this.status = status;
        this.dateTime = dateTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public ShowTime getShowTime() {
        return showTime;
    }

    public void setShowTime(ShowTime showTime) {
        this.showTime = showTime;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public TheaterName getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(TheaterName theaterName) {
        this.theaterName = theaterName;
    }



    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
