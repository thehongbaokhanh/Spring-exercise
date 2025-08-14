package com.example.springbootexercise.repository;

import com.example.springbootexercise.model.BusTickets;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBusTicketsRepository extends JpaRepository<BusTickets, Long> {
    Iterable<BusTickets> findByCustomerName(String customerName);
    Iterable<BusTickets> findByBusRoute(String busRoute);
}
