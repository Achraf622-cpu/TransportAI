package org.example.transport.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseDTO {
    @Schema(description = "Warehouse ID", example = "1")
    private Long id;
    
    @NotBlank(message = "Warehouse name is required")
    @Schema(description = "Warehouse name", example = "Main Warehouse")
    private String name;
    
    @NotBlank(message = "Address is required")
    @Schema(description = "Warehouse address", example = "123 Main St, Lisbon")
    private String address;
    
    @NotNull(message = "Latitude is required")
    @Schema(description = "Warehouse latitude", example = "38.7223")
    private Double latitude;
    
    @NotNull(message = "Longitude is required")
    @Schema(description = "Warehouse longitude", example = "-9.1393")
    private Double longitude;
    
    @NotNull(message = "Opening time is required")
    @JsonFormat(pattern = "HH:mm:ss")
    @Schema(description = "Opening time", example = "08:00:00", type = "string", pattern = "HH:mm:ss")
    private LocalTime openingTime;
    
    @NotNull(message = "Closing time is required")
    @JsonFormat(pattern = "HH:mm:ss")
    @Schema(description = "Closing time", example = "18:00:00", type = "string", pattern = "HH:mm:ss")
    private LocalTime closingTime;
}
