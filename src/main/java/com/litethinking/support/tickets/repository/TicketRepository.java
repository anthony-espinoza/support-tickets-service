package com.litethinking.support.tickets.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.litethinking.support.tickets.repository.entity.TicketEntity;

public interface TicketRepository extends JpaRepository<TicketEntity, String> {

    Page<TicketEntity> findByCustomerEmail(String customerEmail, Pageable pageable);

    List<TicketEntity> findByCustomerEmail(String customerEmail);

}
