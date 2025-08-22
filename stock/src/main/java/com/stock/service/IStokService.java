package com.stock.service;

import com.stock.dto.StokDto;

import java.util.List;

public interface IStokService {

    public StokDto addStok(StokDto stokDto);
    public StokDto getStokById(Long id);
    public StokDto getStokByProductId(Long productId);
    public List<StokDto> findAllStok();
    public StokDto increaseStok(Long productId, Integer amount);
    public void decreaseStok(Long orderId,Long productId,Integer q, Integer amount);
    public StokDto updateStok(Long id, StokDto stokDto);
    public void deleteStok(Long id);
}
