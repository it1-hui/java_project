package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.dto.CourseAdjustQueryDTO;
import com.example.classroom.entity.CourseAdjustApply;
import com.example.classroom.service.CourseAdjustApplyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/adjusts")
public class CourseAdjustApplyController {
    private final CourseAdjustApplyService adjustService;

    public CourseAdjustApplyController(CourseAdjustApplyService adjustService) {
        this.adjustService = adjustService;
    }

    @GetMapping
    public Result<List<CourseAdjustApply>> list(CourseAdjustQueryDTO query) {
        return Result.success(adjustService.list(query));
    }

    @PostMapping
    public Result<Void> save(@RequestBody CourseAdjustApply apply) {
        adjustService.save(apply);
        return Result.success();
    }

    @PutMapping("/{id}/audit")
    public Result<Void> audit(@PathVariable Long id,
                              @RequestParam String status,
                              @RequestParam(required = false) String auditOpinion) {
        adjustService.audit(id, status, auditOpinion);
        return Result.success();
    }
}
