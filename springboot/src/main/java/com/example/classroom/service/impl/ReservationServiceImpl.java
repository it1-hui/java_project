package com.example.classroom.service.impl;

import com.example.classroom.common.Constants;
import com.example.classroom.dto.ReservationQueryDTO;
import com.example.classroom.entity.Classroom;
import com.example.classroom.entity.Reservation;
import com.example.classroom.exception.BusinessException;
import com.example.classroom.mapper.ClassroomMapper;
import com.example.classroom.mapper.ReservationMapper;
import com.example.classroom.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {
    private final ReservationMapper reservationMapper;
    private final ClassroomMapper classroomMapper;

    public ReservationServiceImpl(ReservationMapper reservationMapper, ClassroomMapper classroomMapper) {
        this.reservationMapper = reservationMapper;
        this.classroomMapper = classroomMapper;
    }

    @Override
    public List<Reservation> list(ReservationQueryDTO query) {
        return reservationMapper.selectList(query);
    }

    @Override
    @Transactional
    public void save(Reservation reservation) {
        Classroom room = classroomMapper.selectById(reservation.getClassroomId());
        if (room == null) throw new BusinessException("教室不存在");
        if (!Constants.STATUS_NORMAL.equals(room.getStatus())) throw new BusinessException("该教室当前不可预约");
        if (reservation.getStartSection() > reservation.getEndSection()) throw new BusinessException("开始节次不能大于结束节次");
        if (reservationMapper.countApprovedConflict(reservation) > 0) throw new BusinessException("该时间段已有预约或课程占用");
        reservation.setReservationNo("YY" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        reservation.setStatus(Constants.APPLY_PENDING);
        reservationMapper.insert(reservation);
    }

    @Override
    @Transactional
    public void audit(Long id, String status, String auditOpinion) {
        reservationMapper.updateStatus(id, status, auditOpinion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reservationMapper.deleteById(id);
    }
}
