package com.example.classroom.mapper;

import com.example.classroom.dto.ReservationQueryDTO;
import com.example.classroom.entity.Reservation;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ReservationMapper {
    Reservation selectById(@Param("id") Long id);
    List<Reservation> selectList(ReservationQueryDTO query);
    int insert(Reservation reservation);
    int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("auditOpinion") String auditOpinion);
    int deleteById(@Param("id") Long id);
    int countApprovedConflict(Reservation reservation);
    int countReservation();
}
