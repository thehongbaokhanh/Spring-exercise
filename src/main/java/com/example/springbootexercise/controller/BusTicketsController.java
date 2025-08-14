package com.example.springbootexercise.controller;

import com.example.springbootexercise.model.BusTickets;
import com.example.springbootexercise.model.Movie;
import com.example.springbootexercise.service.bus_tickets.IBusTicketsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bus-tickets")
public class BusTicketsController {
    @Autowired
    private IBusTicketsService busTicketsService;

    @GetMapping("")
    public ResponseEntity<Iterable<BusTickets>> findAll() {
        List<BusTickets> busTickets = (List<BusTickets>) busTicketsService.findAll();
        if (busTickets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(busTickets, HttpStatus.OK);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<BusTickets> findById(@PathVariable Long id) {
        BusTickets busTickets = busTicketsService.findById(id).orElse(null);
        if (busTickets == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(busTickets, HttpStatus.OK);
        }
    }

    @GetMapping("/busRoute/{busRoute}")
    public ResponseEntity<Iterable<BusTickets>> findBybusRoute(@PathVariable String busRoute) {
        List<BusTickets> busTickets = (List<BusTickets>) busTicketsService.findByCustomerName(busRoute);
        if (busTickets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(busTickets, HttpStatus.OK);
        }
    }

    @GetMapping("/customerName/{customerName}")
    public ResponseEntity<Iterable<BusTickets>> findByCustomerName(@PathVariable String customerName) {
        List<BusTickets> busTickets = (List<BusTickets>) busTicketsService.findByCustomerName(customerName);
        if (busTickets.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(busTickets, HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<BusTickets> save(@RequestBody BusTickets busTickets) {
        return new ResponseEntity<>(busTicketsService.save(busTickets), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<BusTickets> update(@PathVariable Long id, @RequestBody BusTickets busTickets) {
        Optional<BusTickets> busTicketsOptional = busTicketsService.findById(id);
        if (!busTicketsOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        busTickets.setTicketId(busTicketsOptional.get().getTicketId());
        return new ResponseEntity<>(busTicketsService.save(busTickets), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<BusTickets> delete(@PathVariable Long id) {
        busTicketsService.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
