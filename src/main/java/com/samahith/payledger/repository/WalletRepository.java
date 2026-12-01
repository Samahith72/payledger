package com.samahith.payledger.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samahith.payledger.domain.Wallet;

public interface WalletRepository extends JpaRepository <Wallet, Long>{

    Optional<Wallet> findByUserId(Long userId);

}
