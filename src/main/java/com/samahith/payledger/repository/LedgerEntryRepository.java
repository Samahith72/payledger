package com.samahith.payledger.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.samahith.payledger.domain.LedgerEntry;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long> {

    @Query("""
        SELECT COALESCE(
            SUM(
                CASE
                    WHEN l.direction = 'CREDIT' THEN l.amount
                    ELSE -l.amount
                END    
            ),0
        )
        FROM LedgerEntry l
        WHERE l.wallet.id = : walletId   
        """)
    BigDecimal calculateBalance(@Param("walltedId") Long walletId);

}
