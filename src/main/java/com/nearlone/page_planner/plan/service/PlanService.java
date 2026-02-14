package com.nearlone.page_planner.plan.service;

import com.nearlone.page_planner.plan.pojo.dto.PlanAddDTO;
import com.nearlone.page_planner.plan.pojo.dto.PlanUpdateDTO;
import com.nearlone.page_planner.plan.pojo.vo.PlanVO;

import java.util.List;

public interface PlanService {
    List<PlanVO> getPlanList(Long userId, String category);
    PlanVO createPlan(Long userId, PlanAddDTO dto);
    PlanVO updatePlan(Long userId, Long planId, PlanUpdateDTO dto);
    void updateProgress(Long userId, Long planId, Integer progress);
    void updateStatus(Long userId, Long planId, String status);
    void deletePlan(Long userId, Long planId);
}
