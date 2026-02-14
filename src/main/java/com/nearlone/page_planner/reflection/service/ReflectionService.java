package com.nearlone.page_planner.reflection.service;

import com.nearlone.page_planner.reflection.pojo.dto.ReflectionSaveDTO;
import com.nearlone.page_planner.reflection.pojo.vo.ReflectionVO;

import java.time.LocalDate;

public interface ReflectionService {
    ReflectionVO getReflectionByDate(Long userId, LocalDate date);
    ReflectionVO saveReflection(Long userId, ReflectionSaveDTO dto);
}
