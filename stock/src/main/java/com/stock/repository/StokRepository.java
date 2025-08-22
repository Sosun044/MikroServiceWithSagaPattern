package com.stock.repository;

import com.stock.dto.StokDto;
import com.stock.model.Stok;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StokRepository extends JpaRepository<Stok,Long> {
    Optional<Stok> findStokByProductId(Long id);
}
