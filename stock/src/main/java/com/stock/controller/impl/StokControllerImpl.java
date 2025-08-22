package com.stock.controller.impl;

import com.stock.controller.IStokController;
import com.stock.dto.StokDto;
import com.stock.service.IStokService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/stok")
public class StokControllerImpl implements IStokController {
    private final IStokService service;

    public StokControllerImpl(IStokService service) {
        this.service = service;
    }
    @PostMapping("/add")
    @Override
    public ResponseEntity<StokDto> addStok(@RequestBody StokDto stokDto) {
        return ResponseEntity.ok(service.addStok(stokDto));
    }
    @GetMapping("find/{id}")
    @Override
    public ResponseEntity<StokDto> getStokById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStokById(id));
    }
    @GetMapping("/find-stok-by-product-id/{productId}")
    @Override
    public ResponseEntity<StokDto> getStokByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(service.getStokByProductId(productId));
    }
    @GetMapping("/find-all")
    @Override
    public ResponseEntity<List<StokDto>> findAllStok() {
        return ResponseEntity.ok(service.findAllStok());
    }
    @GetMapping("/increase/{productId}/{amount}")
    @Override
    public ResponseEntity<StokDto> increaseStok(@PathVariable Long productId,@PathVariable Integer amount) {
        return ResponseEntity.ok(service.increaseStok(productId,amount));
    }

    @GetMapping("/decrease/{productId}/{amount}")
    @Override
    public ResponseEntity<StokDto> decreaseStok(@PathVariable Long productId,@PathVariable Integer amount) {
        return null;
    }

    @PutMapping("/update/{id}")
    @Override
    public ResponseEntity<StokDto> updateStok(@PathVariable Long id,@RequestBody StokDto stokDto) {
        return ResponseEntity.ok(service.updateStok(id,stokDto));
    }
    @DeleteMapping("/delete/{id}")
    @Override
    public ResponseEntity<String> deleteStok(@PathVariable Long id) {
        service.deleteStok(id);
        return ResponseEntity.ok("Silindi");
    }
}
