package com.kane.domain;

import java.math.BigDecimal;

public class Position {

    private BigDecimal shares = BigDecimal.ZERO;
    private BigDecimal netUsdInvestment = BigDecimal.ZERO;

    public BigDecimal getShares() {
        return shares;
    }

    public BigDecimal getNetUsdInvestment() {
        return netUsdInvestment;
    }

    public void buy(BigDecimal qty, BigDecimal usdAmount) {
        shares = shares.add(qty);
        netUsdInvestment = netUsdInvestment.add(usdAmount);
    }

    public void sell(BigDecimal qty, BigDecimal usdAmount) {
        shares = shares.subtract(qty);
        netUsdInvestment = netUsdInvestment.subtract(usdAmount);
    }
}
