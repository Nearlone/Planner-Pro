package com.nearlone.page_planner.reflection.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nearlone.page_planner.reflection.mapper.DailyReflectionMapper;
import com.nearlone.page_planner.reflection.pojo.dto.ReflectionSaveDTO;
import com.nearlone.page_planner.reflection.pojo.entity.DailyReflection;
import com.nearlone.page_planner.reflection.pojo.vo.ReflectionVO;
import com.nearlone.page_planner.reflection.service.ReflectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReflectionServiceImpl extends ServiceImpl<DailyReflectionMapper, DailyReflection> implements ReflectionService {

    @Override
    public ReflectionVO getReflectionByDate(Long userId, LocalDate date) {
        LambdaQueryWrapper<DailyReflection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyReflection::getUserId, userId)
               .eq(DailyReflection::getRecordDate, date);

        DailyReflection reflection = baseMapper.selectOne(wrapper);
        return reflection != null ? convertToVO(reflection) : null;
    }

    @Override
    public ReflectionVO saveReflection(Long userId, ReflectionSaveDTO dto) {
        LambdaQueryWrapper<DailyReflection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyReflection::getUserId, userId)
               .eq(DailyReflection::getRecordDate, dto.getRecordDate());

        DailyReflection reflection = baseMapper.selectOne(wrapper);

        if (reflection != null) {
            reflection.setReflectionText(dto.getReflectionText());
            reflection.setUpdatedAt(LocalDateTime.now());
            baseMapper.updateById(reflection);
        } else {
            reflection = new DailyReflection();
            reflection.setUserId(userId);
            reflection.setRecordDate(dto.getRecordDate());
            reflection.setReflectionText(dto.getReflectionText());
            reflection.setCreatedAt(LocalDateTime.now());
            reflection.setUpdatedAt(LocalDateTime.now());
            baseMapper.insert(reflection);
        }

        return convertToVO(reflection);
    }

    private ReflectionVO convertToVO(DailyReflection reflection) {
        ReflectionVO vo = new ReflectionVO();
        vo.setId(reflection.getId());
        vo.setUserId(reflection.getUserId());
        vo.setRecordDate(reflection.getRecordDate());
        vo.setReflectionText(reflection.getReflectionText());
        vo.setCreatedAt(reflection.getCreatedAt());
        vo.setUpdatedAt(reflection.getUpdatedAt());
        return vo;
    }
}
