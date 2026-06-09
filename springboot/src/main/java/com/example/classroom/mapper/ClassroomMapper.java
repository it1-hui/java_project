package com.example.classroom.mapper;

import com.example.classroom.dto.ClassroomQueryDTO;
import com.example.classroom.dto.ScheduleSuggestDTO;
import com.example.classroom.entity.Classroom;
import com.example.classroom.entity.ClassroomDevice;
import com.example.classroom.vo.BuildingStatisticsVO;
import com.example.classroom.vo.DeviceStatisticsVO;
import com.example.classroom.vo.StatisticsOverviewVO;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ClassroomMapper {
    Classroom selectById(@Param("id") Long id);
    Classroom selectByRoomNo(@Param("roomNo") String roomNo);
    List<Classroom> selectList(ClassroomQueryDTO query);
    List<Classroom> selectSuggestCandidates(ScheduleSuggestDTO dto);
    int insert(Classroom classroom);
    int update(Classroom classroom);
    int deleteById(@Param("id") Long id);

    ClassroomDevice selectDeviceByClassroomId(@Param("classroomId") Long classroomId);
    int insertDevice(ClassroomDevice device);
    int updateDevice(ClassroomDevice device);

    StatisticsOverviewVO selectOverview();
    List<BuildingStatisticsVO> selectBuildingStatistics();
    DeviceStatisticsVO selectDeviceStatistics();
}
