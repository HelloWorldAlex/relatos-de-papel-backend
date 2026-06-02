package com.relatosdepapel.msbookspayments.repository;

import com.relatosdepapel.msbookspayments.model.Purchase; // <-- ¡Añade esta línea!
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
}
