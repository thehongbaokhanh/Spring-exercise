package com.example.springbootexercise.service.bus_tickets;

import com.example.springbootexercise.model.BusTickets;
import com.example.springbootexercise.service.IGenerateService;

public interface IBusTicketsService extends IGenerateService<BusTickets> {
    Iterable<BusTickets> findByCustomerName(String customerName);
    Iterable<BusTickets> findByBusRoute(String busRoute);
}
