package com.example.classroom.service;

import com.example.classroom.dto.ReservationQueryDTO;
import com.example.classroom.entity.Reservation;
import java.util.List;

public interface ReservationService {
    List<Reservation> list(ReservationQueryDTO query);
    void save(Reservation reservation);
    void audit(Long id, String status, String auditOpinion);
    void delete(Long id);
}
