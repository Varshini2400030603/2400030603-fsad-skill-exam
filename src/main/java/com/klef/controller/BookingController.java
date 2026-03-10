package com.klef.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.model.BookingModel;
import com.klef.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController
{
    @Autowired
    BookingService service;

    @PostMapping("/add")
    public BookingModel addBooking(@RequestBody BookingModel b)
    {
        return service.addBooking(b);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        return service.deleteBooking(id);
    }
}