package org.example.transport.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.transport.enums.OptimizationAlgorithm;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Delivery tour with vehicle and route")
public class TourDTO {
    @Schema(description = "Tour ID", example = "1")
    private Long id;
    
    @NotNull(message = "Tour date is required")
    @Schema(description = "Tour date", example = "2024-12-01", required = true)
    private LocalDate tourDate;
    
    @NotNull(message = "Vehicle ID is required")
    @Schema(description = "Assigned vehicle ID", example = "1", required = true)
    private Long vehicleId;
    
    @NotNull(message = "Warehouse ID is required")
    @Schema(description = "Starting warehouse ID", example = "1", required = true)
    private Long warehouseId;
    
    @Schema(description = "List of delivery IDs in tour", example = "[1, 2, 3, 4]")
    private List<Long> deliveryIds;
    
    @Schema(description = "Optimization algorithm used", example = "AI")
    private OptimizationAlgorithm algorithm;
    
    @Schema(description = "Total tour distance in kilometers", example = "25.5")
    private Double totalDistanceKm;
    
    @Schema(description = "Total weight of all deliveries in kg", example = "200.5")
    private Double totalWeightKg;
    
    @Schema(description = "Total volume of all deliveries in m³", example = "5.5")
    private Double totalVolumeM3;
    
    @Schema(description = "Whether the route has been optimized", example = "true")
    private Boolean optimized;
}
