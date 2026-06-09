package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.dto.ReservationQueryDTO;
import com.example.classroom.entity.Reservation;
import com.example.classroom.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public Result<List<Reservation>> list(ReservationQueryDTO query) {
        return Result.success(reservationService.list(query));
    }

    @PostMapping
    public Result<Void> save(@RequestBody Reservation reservation) {
        reservationService.save(reservation);
        return Result.success();
    }

    @PutMapping("/{id}/audit")
    public Result<Void> audit(@PathVariable Long id,
                              @RequestParam String status,
                              @RequestParam(required = false) String auditOpinion) {
        reservationService.audit(id, status, auditOpinion);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return Result.success();
    }
}
