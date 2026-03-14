package com.tugas.tugas_crud_147.controller;

import com.tugas.tugas_crud_147.dto.KtpDto;
import com.tugas.tugas_crud_147.dto.KtpRequest;
import com.tugas.tugas_crud_147.service.KtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ktp")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class KtpController {

    private final KtpService ktpService;

    @PostMapping
    public ResponseEntity<KtpDto> addKtp(@RequestBody KtpRequest request) {
        return ResponseEntity.ok(ktpService.addKtp(request));
    }

    @GetMapping
    public ResponseEntity<List<KtpDto>> getAllKtp() {
        return ResponseEntity.ok(ktpService.getAllKtp());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KtpDto> getKtpById(@PathVariable Integer id) {
        return ResponseEntity.ok(ktpService.getKtpById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KtpDto> updateKtp(@PathVariable Integer id, @RequestBody KtpRequest request) {
        return ResponseEntity.ok(ktpService.updateKtp(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteKtp(@PathVariable Integer id) {
        ktpService.deleteKtp(id);
        return ResponseEntity.ok("KTP deleted successfully");
    }
}