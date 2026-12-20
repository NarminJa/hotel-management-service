package com.example.hotelservicelostandfound.dto;

import com.example.hotelservicelostandfound.enums.ItemStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LostAndFoundDto {
    private Long itemId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private Long roomId;
    private String foundBy;
}
