package com.assetmanagement.repository;

import com.assetmanagement.entity.Employee;
import com.assetmanagement.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByTicketStatus(String ticketStatus);

    List<Ticket> findByEmployee(Employee employee);

    List<Ticket> findByEmployeeEmpId(Long empId);

    long countByTicketStatusIn(List<String> statuses);
}
