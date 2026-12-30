package com.moe.myfamilybudget.domain.treasury.core.persistence;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository autonome du domaine Tresorerie (DB-1060), sans lien avec {@code BudgetDataEntity}.
 * Additif : pas encore branche sur les adapters (bascule en DB-1061).
 */
@Repository
public interface CashflowChargeRepository extends JpaRepository<CashflowChargeEntity, Long> {

    List<CashflowChargeEntity> findAllByOrderByPositionAsc();

    List<CashflowChargeEntity> findAllByWorkspaceIdOrderByPositionAsc(UUID workspaceId);

    void deleteAllByWorkspaceId(UUID workspaceId);
}
