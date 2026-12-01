
package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.TransferHistoryRequestDTO;
import com.example.demo.dto.TransferHistoryResponseDTO;

public interface TransferHistoryService {

    TransferHistoryResponseDTO createTransfer(TransferHistoryRequestDTO requestDTO);

    List<TransferHistoryResponseDTO> getAllTransfers();

    TransferHistoryResponseDTO getTransferById(Long id);

    void deleteTransfer(Long id);
}
