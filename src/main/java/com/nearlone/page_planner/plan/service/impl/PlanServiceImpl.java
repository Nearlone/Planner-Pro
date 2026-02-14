package com.nearlone.page_planner.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nearlone.page_planner.common.exception.BusinessException;
import com.nearlone.page_planner.plan.mapper.LongTermPlanMapper;
import com.nearlone.page_planner.plan.pojo.dto.PlanAddDTO;
import com.nearlone.page_planner.plan.pojo.dto.PlanUpdateDTO;
import com.nearlone.page_planner.plan.pojo.entity.LongTermPlan;
import com.nearlone.page_planner.plan.pojo.vo.PlanVO;
import com.nearlone.page_planner.plan.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl extends ServiceImpl<LongTermPlanMapper, LongTermPlan> implements PlanService {

    @Override
    public List<PlanVO> getPlanList(Long userId, String category) {
        LambdaQueryWrapper<LongTermPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LongTermPlan::getUserId, userId);
        if (category != null && !category.isEmpty()) {
            wrapper.eq(LongTermPlan::getCategory, category);
        }
        wrapper.orderByDesc(LongTermPlan::getCreatedAt);

        return baseMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public PlanVO createPlan(Long userId, PlanAddDTO dto) {
        LongTermPlan plan = new LongTermPlan();
        plan.setUserId(userId);
        plan.setTitle(dto.getTitle());
        plan.setDescription(dto.getDescription());
        plan.setCategory(dto.getCategory());
        plan.setProgress(0);
        plan.setStatus("active"); // 建议使用纯英文状态码，前端再做中文映射

        // ✅ 新增：接收截止日期
        plan.setDueDate(dto.getDueDate());

        plan.setCreatedAt(LocalDateTime.now());
        plan.setUpdatedAt(LocalDateTime.now());

        baseMapper.insert(plan);
        return convertToVO(plan);
    }

    @Override
    public PlanVO updatePlan(Long userId, Long planId, PlanUpdateDTO dto) {
        LongTermPlan plan = getPlanByIdAndUserId(planId, userId);

        plan.setTitle(dto.getTitle());
        plan.setDescription(dto.getDescription());
        plan.setCategory(dto.getCategory());

        // ✅ 新增：允许修改截止日期
        plan.setDueDate(dto.getDueDate());

        plan.setUpdatedAt(LocalDateTime.now());

        baseMapper.updateById(plan);
        return convertToVO(plan);
    }

    @Override
    public void updateProgress(Long userId, Long planId, Integer progress) {
        LongTermPlan plan = getPlanByIdAndUserId(planId, userId);

        if (progress < 0 || progress > 100) {
            throw new BusinessException("进度值必须在0-100之间");
        }

        plan.setProgress(progress);

        // 联动小细节：如果进度拖到了 100，自动将状态改为完成
        if (progress == 100 && !"completed".equals(plan.getStatus())) {
            plan.setStatus("completed");
            plan.setCompletedAt(LocalDate.now());
        }

        plan.setUpdatedAt(LocalDateTime.now());
        baseMapper.updateById(plan);
    }

    @Override
    public void updateStatus(Long userId, Long planId, String status) {
        LongTermPlan plan = getPlanByIdAndUserId(planId, userId);

        plan.setStatus(status);

        // ✅ 核心业务逻辑：状态联动完成日期
        if ("completed".equals(status) || "已完成".equals(status)) {
            // 标记为完成时，记录当天的日期
            plan.setCompletedAt(LocalDate.now());
            plan.setProgress(100); // 顺便把进度条拉满
        } else {
            // 如果从“已完成”又退回了“进行中”，则清空完成日期
            plan.setCompletedAt(null);
        }

        plan.setUpdatedAt(LocalDateTime.now());
        baseMapper.updateById(plan);
    }

    @Override
    public void deletePlan(Long userId, Long planId) {
        LongTermPlan plan = getPlanByIdAndUserId(planId, userId);
        baseMapper.deleteById(plan.getId());
    }

    private LongTermPlan getPlanByIdAndUserId(Long planId, Long userId) {
        LambdaQueryWrapper<LongTermPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LongTermPlan::getId, planId)
                .eq(LongTermPlan::getUserId, userId);
        LongTermPlan plan = baseMapper.selectOne(wrapper);

        if (plan == null) {
            throw new BusinessException("计划不存在或无权访问");
        }
        return plan;
    }

    private PlanVO convertToVO(LongTermPlan plan) {
        PlanVO vo = new PlanVO();
        vo.setId(plan.getId());
        vo.setUserId(plan.getUserId());
        vo.setTitle(plan.getTitle());
        vo.setDescription(plan.getDescription());
        vo.setCategory(plan.getCategory());
        vo.setProgress(plan.getProgress());
        vo.setStatus(plan.getStatus());

        // ✅ 新增：装载给前端展示的日期
        vo.setDueDate(plan.getDueDate());
        vo.setCompletedAt(plan.getCompletedAt());

        vo.setCreatedAt(plan.getCreatedAt());
        vo.setUpdatedAt(plan.getUpdatedAt());
        return vo;
    }
}