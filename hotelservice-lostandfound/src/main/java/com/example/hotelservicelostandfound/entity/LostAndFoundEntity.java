package com.example.hotelservicelostandfound.entity;



import com.example.hotelservicelostandfound.enums.ItemStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringExclude;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="lost_and_found")
@Data
public class LostAndFoundEntity {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long itemId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private Long roomId;
    private String foundBy;
    @Enumerated(EnumType.STRING)
    private ItemStatus itemStatus;
}
