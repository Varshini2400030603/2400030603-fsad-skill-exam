package com.klef.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.model.BookingModel;
import com.klef.repo.BookingRepo;

@Service
public class BookingService
{
    @Autowired
    BookingRepo repo;

    public BookingModel addBooking(BookingModel b)
    {
        return repo.save(b);
    }

    public String deleteBooking(int id)
    {
        repo.deleteById(id);
        return "Booking Deleted Successfully";
    }
}