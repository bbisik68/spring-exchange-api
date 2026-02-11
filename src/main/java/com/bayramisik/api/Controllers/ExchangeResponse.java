package com.bayramisik.api.Controllers;

import java.util.Map;

public record ExchangeResponse(
        String result,
        String base_code,
        Map<String, Double> conversion_rates
) {}
