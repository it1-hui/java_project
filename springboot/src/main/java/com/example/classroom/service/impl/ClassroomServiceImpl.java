package com.example.classroom.service.impl;

import com.example.classroom.dto.ClassroomQueryDTO;
import com.example.classroom.entity.Classroom;
import com.example.classroom.entity.ClassroomDevice;
import com.example.classroom.exception.BusinessException;
import com.example.classroom.mapper.ClassroomMapper;
import com.example.classroom.service.ClassroomService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ClassroomServiceImpl implements ClassroomService {
    private final ClassroomMapper classroomMapper;

    public ClassroomServiceImpl(ClassroomMapper classroomMapper) {
        this.classroomMapper = classroomMapper;
    }

    @Override
    public List<Classroom> list(ClassroomQueryDTO query) {
        return classroomMapper.selectList(query);
    }

    @Override
    public Classroom detail(Long id) {
        Classroom classroom = classroomMapper.selectById(id);
        if (classroom == null) {
            throw new BusinessException("教室不存在");
        }
        return classroom;
    }

    @Override
    @Transactional
    public void save(Classroom classroom) {
        if (classroomMapper.selectByRoomNo(classroom.getRoomNo()) != null) {
            throw new BusinessException("教室编号已存在");
        }
        if (classroom.getStatus() == null || classroom.getStatus().trim().isEmpty()) {
            classroom.setStatus("正常");
        }
        classroomMapper.insert(classroom);
        ClassroomDevice device = classroom.getDevice();
        if (device != null) {
            device.setClassroomId(classroom.getId());
            classroomMapper.insertDevice(device);
        }
    }

    @Override
    @Transactional
    public void update(Classroom classroom) {
        Classroom old = classroomMapper.selectByRoomNo(classroom.getRoomNo());
        if (old != null && !old.getId().equals(classroom.getId())) {
            throw new BusinessException("教室编号已存在");
        }
        classroomMapper.update(classroom);
        ClassroomDevice device = classroom.getDevice();
        if (device != null) {
            device.setClassroomId(classroom.getId());
            ClassroomDevice exists = classroomMapper.selectDeviceByClassroomId(classroom.getId());
            if (exists == null) {
                classroomMapper.insertDevice(device);
            } else {
                classroomMapper.updateDevice(device);
            }
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        classroomMapper.deleteById(id);
    }
}
