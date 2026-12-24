package com.museum.dto;

import lombok.Data;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class ReservationRequest {
    
    @NotNull(message = "展览ID不能为空")
    private Long exhibitionId;
    
    @NotNull(message = "预约日期不能为空")
    @Future(message = "预约日期必须是未来时间")
    private LocalDate reservationDate;
    
    @Min(value = 1, message = "参观人数至少为1人")
    private Integer visitors = 1;
} 