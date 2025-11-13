package org.example.transport.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.transport.enums.VehicleType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Vehicle in the fleet")
public class VehicleDTO {
    @Schema(description = "Vehicle ID", example = "1")
    private Long id;
    
    @NotBlank(message = "Registration number is required")
    @Schema(description = "Vehicle registration number", example = "AA-12-BB", required = true)
    private String registrationNumber;
    
    @NotNull(message = "Vehicle type is required")
    @Schema(description = "Vehicle type (VAN, TRUCK, BIKE)", example = "VAN", required = true)
    private VehicleType type;
    
    @Schema(description = "Maximum weight capacity in kg", example = "800.0")
    private Double maxWeightKg;
    
    @Schema(description = "Maximum volume capacity in m³", example = "10.0")
    private Double maxVolumeM3;
    
    @Schema(description = "Vehicle availability status", example = "true")
    private Boolean available;
}
