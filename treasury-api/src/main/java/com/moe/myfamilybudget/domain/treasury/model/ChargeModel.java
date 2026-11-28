package com.moe.myfamilybudget.domain.treasury.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public record ChargeModel(
    String id,
    String label,
    BigDecimal monthly,
    String start,
    String end,
    BigDecimal growthRate,
    String categoryId,
    String notes,
    List<Integer> dueMonths
) {
    public ChargeModel {
        dueMonths = dueMonths == null ? List.of() : List.copyOf(dueMonths);
    }

    public ChargeModel(
        String id,
        String label,
        BigDecimal monthly,
        String start,
        String end,
        BigDecimal growthRate,
        String categoryId,
        String notes
    ) {
        this(id, label, monthly, start, end, growthRate, categoryId, notes, List.of());
    }

    public BigDecimal getEffectiveMonthly() {
        return monthly != null ? monthly : BigDecimal.ZERO;
    }

    public BigDecimal getEffectiveGrowthRate(BigDecimal defaultInflationRate) {
        if (growthRate != null) {
            return growthRate;
        }
        return defaultInflationRate != null ? defaultInflationRate : BigDecimal.ZERO;
    }

    /**
     * Montant attendu lors d'une échéance réelle.
     * Pour une ligne périodique (dueMonths non vide) : monthly * 12 / nombre_de_mois_d_echeance.
     * Pour une ligne mensuelle standard (dueMonths vide) : retourne le montant mensuel effectif.
     */
    public BigDecimal getAmountPerDueOccurrence() {
        BigDecimal effective = getEffectiveMonthly();
        int count = (dueMonths == null || dueMonths.isEmpty()) ? 12 : dueMonths.size();
        return effective.multiply(BigDecimal.valueOf(12))
            .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getDueAmount() {
        return getAmountPerDueOccurrence();
    }
}
