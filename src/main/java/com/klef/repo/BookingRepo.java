package com.klef.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.model.BookingModel;

public interface BookingRepo extends JpaRepository<BookingModel, Integer>
{

}