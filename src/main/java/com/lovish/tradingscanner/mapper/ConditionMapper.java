package com.lovish.tradingscanner.mapper;

import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.entity.*;

public class ConditionMapper {

	public static Condition toEntity(ConditionDto dto) {

		Condition condition = new Condition();

		condition.setTimeframe(dto.getTimeframe());
		condition.setLeftIndicator(dto.getLeftIndicator());
		condition.setLeftPeriod(dto.getLeftPeriod());
		condition.setOperator(dto.getOperator());
		condition.setRightIndicator(dto.getRightIndicator());
		condition.setRightValue(dto.getRightValue());
		condition.setRightType(dto.getRightType());
		condition.setRightPeriod(dto.getRightPeriod());

		// SuperTrend parameters
		condition.setAtrPeriod(dto.getAtrPeriod());
		condition.setMultiplier(dto.getMultiplier());

		return condition;
	}

	public static ConditionDto toDto(Condition condition) {

		ConditionDto dto = new ConditionDto();

		dto.setTimeframe(condition.getTimeframe());
		dto.setLeftIndicator(condition.getLeftIndicator());
		dto.setLeftPeriod(condition.getLeftPeriod());
		dto.setOperator(condition.getOperator());
		dto.setRightIndicator(condition.getRightIndicator());
		dto.setRightValue(condition.getRightValue());
		dto.setRightType(condition.getRightType());
		dto.setRightPeriod(condition.getRightPeriod());

		// SuperTrend parameters
		dto.setAtrPeriod(condition.getAtrPeriod());
		dto.setMultiplier(condition.getMultiplier());

		return dto;
	}
}
