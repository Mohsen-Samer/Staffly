
package com.example.demo.controller;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.demo.dto.TransferHistoryRequestDTO;
import com.example.demo.dto.TransferHistoryResponseDTO;
import com.example.demo.service.TransferHistoryService;

@RestController
@RequestMapping("/api/transfers")
@CrossOrigin(origins = {
    "http://localhost:5500",
    "http://127.0.0.1:5500"
})
public class TransferHistoryController {

    private final TransferHistoryService transferHistoryService;

    public TransferHistoryController(
            TransferHistoryService transferHistoryService) {

        this.transferHistoryService = transferHistoryService;
    }

    // Create Transfer
    @PostMapping
    public TransferHistoryResponseDTO createTransfer(
            @Valid @RequestBody TransferHistoryRequestDTO requestDTO) {

        return transferHistoryService.createTransfer(requestDTO);
    }

    // Get All Transfers
    @GetMapping
    public List<TransferHistoryResponseDTO> getAllTransfers() {
        return transferHistoryService.getAllTransfers();
    }

    // Get Transfer By ID
    @GetMapping("/{id}")
    public TransferHistoryResponseDTO getTransferById(
            @PathVariable Long id) {

        return transferHistoryService.getTransferById(id);
    }

    // Delete Transfer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransfer(@PathVariable Long id) {

        transferHistoryService.deleteTransfer(id);

        return ResponseEntity.noContent().build();
    }
}
