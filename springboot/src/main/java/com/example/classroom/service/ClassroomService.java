package com.example.classroom.service;

import com.example.classroom.dto.ClassroomQueryDTO;
import com.example.classroom.entity.Classroom;
import java.util.List;

public interface ClassroomService {
    List<Classroom> list(ClassroomQueryDTO query);
    Classroom detail(Long id);
    void save(Classroom classroom);
    void update(Classroom classroom);
    void delete(Long id);
}
