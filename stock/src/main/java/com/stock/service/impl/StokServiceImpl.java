package com.stock.service.impl;

import com.stock.dto.StokDto;
import com.stock.mapper.StokMapper;
import com.stock.model.StockReserveEvent;
import com.stock.model.Stok;
import com.stock.model.StokEvent;
import com.stock.model.StokStatus;
import com.stock.repository.StokRepository;
import com.stock.service.IStokService;
import com.stock.service.StokProducer;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StokServiceImpl implements IStokService {
    private final StokRepository stokRepository;
    private final StokMapper stokMapper;
    private final StokProducer stokProducer;

    public StokServiceImpl(StokRepository stokRepository, StokMapper stokMapper, StokProducer stokProducer) {
        this.stokRepository = stokRepository;
        this.stokMapper = stokMapper;
        this.stokProducer = stokProducer;
    }

    @Override
    public StokDto addStok(StokDto stokDto) {
        Stok stok  = stokMapper.toEntity(stokDto);
        Stok newStok = stokRepository.save(stok);
        return stokMapper.toDto(newStok);
    }

    @Override
    public StokDto getStokById(Long id) {
        Stok stok = stokRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Stok not found"));

        return stokMapper.toDto(stok);
    }

    @Override
    public StokDto getStokByProductId(Long productId) {
        Stok stok = stokRepository.findStokByProductId(productId).orElseThrow(()-> new EntityNotFoundException("Stok not found"));


        return stokMapper.toDto(stok);
    }

    @Override
    public List<StokDto> findAllStok() {
        List<Stok> stoks = stokRepository.findAll();

        return stoks.stream()
                .map(stokMapper::toDto).toList();
    }

    @Override
    public StokDto increaseStok(Long productId, Integer amount) {
        Stok stok = stokRepository.findStokByProductId(productId).orElseThrow(()-> new EntityNotFoundException("Stok not found"));
        stok.setQuantity(stok.getQuantity() + amount);
        return stokMapper.toDto(stokRepository.save(stok));
    }



    @Override
    public void decreaseStok(Long orderId,Long productId,Integer q, Integer amount) {
        Stok stok = stokRepository.findStokByProductId(productId).orElseThrow(()-> new EntityNotFoundException("Stok not found"));
        if (stok.getQuantity() < amount) {
            stokProducer.sendStockEvent(new StockReserveEvent(orderId,productId,q, StokStatus.FAILED));
            return;
        }
        stok.setQuantity(stok.getQuantity() - amount);
        stokRepository.save(stok);
        stokProducer.sendStockEvent(new StockReserveEvent(orderId,productId,q, StokStatus.RESERVED));
    }

    @Override
    public StokDto updateStok(Long id,StokDto stokDto) {
        Stok stok = stokRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Stok not found"));
        stok.setProductId(stokDto.getProductId());
        stok.setQuantity(stokDto.getQuantity());
        return stokMapper.toDto(stokRepository.save(stok));
    }

    @Override
    public void deleteStok(Long id) {
        Stok stok = stokRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Stok not found"));
        stokRepository.delete(stok);
    }

}
