package com.lovish.tradingscanner.scannerEngine;

import com.lovish.tradingscanner.dto.*;

public interface ConditionEvaluator {

	boolean evaluate(StockInfo stock, ConditionDto condition);

}
