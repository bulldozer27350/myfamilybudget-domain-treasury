package com.moe.myfamilybudget.domain.treasury.core.persistence;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.moe.myfamilybudget.domain.treasury.model.ChargeModel;

import static org.assertj.core.api.Assertions.assertThat;

class CashflowEntityMapperTest {

    @Test
    @DisplayName("ChargeModel calcule le montant par échéance correctement selon dueMonths")
    void testChargeModelAmountPerOccurrence() {
        // Ligne mensuelle classique (dueMonths vide ou null) : 100€/mois -> 100€ par échéance
        ChargeModel monthlyCharge = new ChargeModel(
            "c1", "Loyer", BigDecimal.valueOf(100), null, null, null, "cat", "notes"
        );
        assertThat(monthlyCharge.getEffectiveMonthly()).isEqualByComparingTo(BigDecimal.valueOf(100));
        assertThat(monthlyCharge.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(100));
        assertThat(monthlyCharge.dueMonths()).isEmpty();

        // Ligne trimestrielle (4 échéances) : 100€/mois provisionné (1200€/an) -> 300€ par échéance (1200 / 4)
        ChargeModel quarterlyCharge = new ChargeModel(
            "c2", "Assurance", BigDecimal.valueOf(100), null, null, null, "cat", "notes", List.of(3, 6, 9, 12)
        );
        assertThat(quarterlyCharge.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(300));

        // Ligne annuelle (1 échéance) : 50€/mois (600€/an) -> 600€ par échéance
        ChargeModel annualCharge = new ChargeModel(
            "c3", "Taxe foncière", BigDecimal.valueOf(50), null, null, null, "cat", "notes", List.of(10)
        );
        assertThat(annualCharge.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(600));

        // Ligne semestrielle (2 échéances) : 100€/mois -> 600€ par échéance
        ChargeModel semiAnnualCharge = new ChargeModel(
            "c4", "Semestriel", BigDecimal.valueOf(100), null, null, null, "cat", "notes", List.of(5, 11)
        );
        assertThat(semiAnnualCharge.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(600));
    }

    @Test
    @DisplayName("CashflowEntityMapper mappe dueMonths vers entity et inversement")
    void testCashflowEntityMapperChargeDueMonths() {
        ChargeModel model = new ChargeModel(
            "c1", "Assurance auto", BigDecimal.valueOf(80), "2026-01", "2026-12", BigDecimal.ZERO, "cat1", "notes", List.of(3, 9)
        );

        CashflowChargeEntity entity = CashflowEntityMapper.toEntity(model, 1);
        assertThat(entity.getUid()).isEqualTo("c1");
        assertThat(entity.getDueMonths()).isEqualTo("3,9");

        ChargeModel convertedBack = CashflowEntityMapper.toModel(entity);
        assertThat(convertedBack.id()).isEqualTo("c1");
        assertThat(convertedBack.dueMonths()).containsExactly(3, 9);
        assertThat(convertedBack.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(480)); // 80 * 12 / 2
    }

    @Test
    @DisplayName("CashflowEntityMapper gère les charges sans dueMonths (null ou vide)")
    void testCashflowEntityMapperChargeWithoutDueMonths() {
        ChargeModel model = new ChargeModel(
            "c2", "Internet", BigDecimal.valueOf(35), null, null, null, "cat1", null
        );

        CashflowChargeEntity entity = CashflowEntityMapper.toEntity(model, 0);
        assertThat(entity.getDueMonths()).isNull();

        ChargeModel convertedBack = CashflowEntityMapper.toModel(entity);
        assertThat(convertedBack.dueMonths()).isEmpty();
        assertThat(convertedBack.getAmountPerDueOccurrence()).isEqualByComparingTo(BigDecimal.valueOf(35));
    }

    @Test
    @DisplayName("Format et parse de dueMonths trie et déduplique les mois")
    void testFormatAndParseDueMonths() {
        String formatted = CashflowEntityMapper.formatDueMonths(List.of(12, 3, 6, 3));
        assertThat(formatted).isEqualTo("3,3,6,12");

        List<Integer> parsed = CashflowEntityMapper.parseDueMonths("10, 2, 5");
        assertThat(parsed).containsExactly(2, 5, 10);
    }

    @Test
    @DisplayName("Les constructeurs rétro-compatibles de ChargeModel valent certain = false (PROV-12)")
    void testChargeModelCertainDefaultsToFalse() {
        ChargeModel legacyCharge = new ChargeModel(
            "c1", "Loyer", BigDecimal.valueOf(100), null, null, null, "cat", "notes"
        );
        assertThat(legacyCharge.certain()).isFalse();

        ChargeModel prov01Charge = new ChargeModel(
            "c2", "Assurance", BigDecimal.valueOf(100), null, null, null, "cat", "notes", List.of(3, 9)
        );
        assertThat(prov01Charge.certain()).isFalse();
    }

    @Test
    @DisplayName("CashflowEntityMapper mappe certain vers entity et inversement (PROV-12)")
    void testCashflowEntityMapperChargeCertain() {
        ChargeModel certainCharge = new ChargeModel(
            "c1", "Assurance auto", BigDecimal.valueOf(80), "2026-01", "2026-12", BigDecimal.ZERO, "cat1", "notes", List.of(3, 9), true
        );
        CashflowChargeEntity certainEntity = CashflowEntityMapper.toEntity(certainCharge, 0);
        assertThat(certainEntity.isCertain()).isTrue();
        assertThat(CashflowEntityMapper.toModel(certainEntity).certain()).isTrue();

        ChargeModel uncertainCharge = new ChargeModel(
            "c2", "Loisirs", BigDecimal.valueOf(50), null, null, null, "cat2", "notes", List.of(), false
        );
        CashflowChargeEntity uncertainEntity = CashflowEntityMapper.toEntity(uncertainCharge, 1);
        assertThat(uncertainEntity.isCertain()).isFalse();
        assertThat(CashflowEntityMapper.toModel(uncertainEntity).certain()).isFalse();
    }
}
