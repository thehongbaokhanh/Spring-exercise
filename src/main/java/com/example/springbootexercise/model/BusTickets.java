package com.example.springbootexercise.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "bus_tickets")
@Data
public class BusTickets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;
    private String customerName;
    private String busRoute;
    private Date departureDate;
    private String seatNumber;
    private Double price;
}
