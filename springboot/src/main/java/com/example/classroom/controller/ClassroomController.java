package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.dto.ClassroomQueryDTO;
import com.example.classroom.entity.Classroom;
import com.example.classroom.service.ClassroomService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/classrooms")
public class ClassroomController {
    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @GetMapping
    public Result<List<Classroom>> list(ClassroomQueryDTO query) {
        return Result.success(classroomService.list(query));
    }

    @GetMapping("/{id}")
    public Result<Classroom> detail(@PathVariable Long id) {
        return Result.success(classroomService.detail(id));
    }

    @PostMapping
    public Result<Void> save(@RequestBody Classroom classroom) {
        classroomService.save(classroom);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Classroom classroom) {
        classroomService.update(classroom);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        classroomService.delete(id);
        return Result.success();
    }
}
