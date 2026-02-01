package com.kane;

import com.kane.domain.Position;
import com.kane.service.ReportService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ReportServiceTest {

    @Test
    void render_filtersOutZeroSharePositions() {
        var reportService = new ReportService();

        Position aapl = new Position();
        aapl.buy(new BigDecimal("5"), new BigDecimal("500.00"));

        Position tsla = new Position();

        Map<String, Position> portfolio = new HashMap<>();
        portfolio.put("AAPL", aapl);
        portfolio.put("TSLA", tsla);

        String report = reportService.render(portfolio);

        assertTrue(report.contains("AAPL"));
        assertFalse(report.contains("TSLA"));
    }

    @Test
    void render_roundsUsdToTwoDecimals() {
        var reportService = new ReportService();

        Position aapl = new Position();
        aapl.buy(new BigDecimal("1"), new BigDecimal("10.129")); // should print 10.13

        Map<String, Position> portfolio = Map.of("AAPL", aapl);

        String report = reportService.render(portfolio);
        assertTrue(report.contains("10.13"));
    }

    @Test
    void render_sortsTickersAlphabetically() {
        var reportService = new ReportService();

        Position msft = new Position();
        msft.buy(new BigDecimal("1"), new BigDecimal("10.00"));

        Position aapl = new Position();
        aapl.buy(new BigDecimal("1"), new BigDecimal("10.00"));

        Map<String, Position> portfolio = new HashMap<>();
        portfolio.put("MSFT", msft);
        portfolio.put("AAPL", aapl);

        String report = reportService.render(portfolio);

        int idxAapl = report.indexOf("AAPL");
        int idxMsft = report.indexOf("MSFT");

        assertTrue(idxAapl >= 0 && idxMsft >= 0);
        assertTrue(idxAapl < idxMsft);
    }
}