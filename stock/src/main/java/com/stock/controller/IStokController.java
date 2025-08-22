package com.stock.controller;

import com.stock.dto.StokDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IStokController {
    public ResponseEntity<StokDto> addStok(StokDto stokDto);
    public ResponseEntity<StokDto> getStokById(Long id);
    public ResponseEntity<StokDto> getStokByProductId(Long productId);
    public ResponseEntity<List<StokDto>> findAllStok();
    public ResponseEntity<StokDto> increaseStok(Long productId, Integer amount);
    public ResponseEntity<StokDto> decreaseStok(Long productId, Integer amount);
    public ResponseEntity<StokDto> updateStok(Long id, StokDto stokDto);
    public ResponseEntity<String> deleteStok(Long id);
}
