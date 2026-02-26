package com.example.demo.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.demo.Exception.ShowSeatNotAvailable;
import com.example.demo.model.Ticket;
import com.example.demo.model.User;
import com.example.demo.service.TicketService;

@Controller
public class TicketController {

    TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    /*
     It is always a good idea to handle the exception either in the top most layer (Controller)
     or the bottommost layer (Service). It is not a good practice to handle an exception
     anywhere in the interacting layers in between
     */

    public Ticket bookTicket(Long showId, List<Long> showSeatsId, User user) throws ShowSeatNotAvailable {
      return  ticketService.bookTicket(showId, showSeatsId, user);
    }

}
