package com.kane.service;

import com.kane.domain.Position;
import org.springframework.stereotype.Service;

import java.math.RoundingMode;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {

    public String render(Map<String, Position> portfolio) {

        return portfolio.entrySet().stream()
                .filter(e -> e.getValue().getShares().signum() > 0)
                .sorted(Map.Entry.comparingByKey())
                .map(e -> e.getKey()
                        + " | shares=" + e.getValue().getShares()
                        + " | netUsd="
                        + e.getValue().getNetUsdInvestment()
                        .setScale(2, RoundingMode.HALF_UP))
                .collect(Collectors.joining("\n"));
    }
}
