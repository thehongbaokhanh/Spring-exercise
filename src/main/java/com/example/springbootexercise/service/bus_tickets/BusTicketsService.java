package com.example.springbootexercise.service.bus_tickets;

import com.example.springbootexercise.model.BusTickets;
import com.example.springbootexercise.repository.IBusTicketsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BusTicketsService implements IBusTicketsService {
    @Autowired
    private IBusTicketsRepository busTicketsRepository;
    @Override
    public Iterable<BusTickets> findAll() {
        return busTicketsRepository.findAll();
    }

    @Override
    public Optional<BusTickets> findById(Long id) {
        return busTicketsRepository.findById(id);
    }

    @Override
    public BusTickets save(BusTickets busTickets) {
        return busTicketsRepository.save(busTickets);
    }

    @Override
    public void delete(Long id) {
        busTicketsRepository.deleteById(id);
    }

    @Override
    public Iterable<BusTickets> findByCustomerName(String customerName) {
        return busTicketsRepository.findByCustomerName(customerName);
    }

    @Override
    public Iterable<BusTickets> findByBusRoute(String busRoute) {
        return busTicketsRepository.findByBusRoute(busRoute);
    }
}
