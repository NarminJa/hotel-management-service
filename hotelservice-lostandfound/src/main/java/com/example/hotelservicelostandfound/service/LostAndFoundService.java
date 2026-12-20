package com.example.hotelservicelostandfound.service;

import com.example.hotelservicelostandfound.client.RoomClient;
import com.example.hotelservicelostandfound.dto.LostAndFoundDto;
import com.example.hotelservicelostandfound.dto.RoomDto;
import com.example.hotelservicelostandfound.entity.LostAndFoundEntity;
import com.example.hotelservicelostandfound.enums.ItemStatus;
import com.example.hotelservicelostandfound.enums.StatusUpdateKeyword;
import com.example.hotelservicelostandfound.exception.LostAndFoundReportNotFoundException;
import com.example.hotelservicelostandfound.mapper.LostAndFoundMapper;
import com.example.hotelservicelostandfound.repository.LostAndFoundRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor

public class LostAndFoundService {
    private final LostAndFoundRepository lostAndFoundRepository;
    private final RoomClient roomClient;
    private final LostAndFoundMapper lostAndFoundMapper;

    public LostAndFoundEntity createLostAndFoundReport(LostAndFoundDto report){
        RoomDto roomDto = roomClient.getRoomById(report.getRoomId());
        if (roomDto == null) {
            throw new RuntimeException("Room not found");
        }
        if (report.getItemName()==null){
            throw new RuntimeException("Item name cannot be null");
        }
        if (report.getFoundDate().isAfter(LocalDate.now())){
            throw new RuntimeException("Found date cannot be in the future");
        }
        LostAndFoundEntity lostAndFoundEntity = lostAndFoundMapper.toEntity(report);
        lostAndFoundEntity.setItemStatus(ItemStatus.FOUND);
        return lostAndFoundRepository.save(lostAndFoundEntity);
    }

    public LostAndFoundDto getReport(Long id){
        LostAndFoundEntity report = lostAndFoundRepository.findById(id).orElseThrow(()->new LostAndFoundReportNotFoundException("Report is not found"));
        return lostAndFoundMapper.toDto(report);
    }

    public List<LostAndFoundDto> getAllReports(){
        return lostAndFoundRepository.findAll().stream().map(lostAndFoundMapper::toDto).toList();
    }

    public void updateReport(Long id, StatusUpdateKeyword keyword){
        LostAndFoundEntity report = lostAndFoundRepository.findById(id).orElseThrow(()->new LostAndFoundReportNotFoundException("Report is not found"));
        if (keyword==StatusUpdateKeyword.DEMANDED){
            report.setItemStatus(ItemStatus.CLAIMED);
        }
        if (keyword==StatusUpdateKeyword.DISPOSED){
            report.setItemStatus(ItemStatus.DISCARDED);
        }
        lostAndFoundRepository.save(report);
    }


}
