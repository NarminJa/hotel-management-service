package com.example.hotelservicelostandfound.controller;

import com.example.hotelservicelostandfound.dto.LostAndFoundDto;
import com.example.hotelservicelostandfound.entity.LostAndFoundEntity;
import com.example.hotelservicelostandfound.enums.StatusUpdateKeyword;
import com.example.hotelservicelostandfound.service.LostAndFoundService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lost-and-found")
@RequiredArgsConstructor
public class LostAndFoundController {
    private final LostAndFoundService lostAndFoundService;
    @PostMapping
    public LostAndFoundEntity createLostAndFoundReport(@RequestBody LostAndFoundDto lostAndFoundDto){
        return lostAndFoundService.createLostAndFoundReport(lostAndFoundDto);
    }

    @GetMapping("/{id}")
    public LostAndFoundDto getLostAndFoundReportById(@PathVariable Long id){
        return lostAndFoundService.getReport(id);
    }

    @GetMapping
    public List<LostAndFoundDto> getAllLostAndFoundReports(){
        return lostAndFoundService.getAllReports();
    }

    @PatchMapping("/{id}/status")
    public void updateReport(@PathVariable Long id, @RequestParam StatusUpdateKeyword keyword){
        returned: lostAndFoundService.updateReport(id,keyword);
    }
}
