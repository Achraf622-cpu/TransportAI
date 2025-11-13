package org.example.transport.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.transport.enums.DeliveryStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Delivery order for a customer")
public class DeliveryDTO {
    @Schema(description = "Delivery ID", example = "1")
    private Long id;
    
    // V2.0 - Customer reference
    @NotNull(message = "Customer ID is required")
    @Schema(description = "Customer ID for this delivery", example = "1", required = true)
    private Long customerId;
    
    @Schema(description = "Customer name (read-only)", example = "Customer A - Downtown")
    private String customerName; // For display purposes
    
    // Optional specific address override
    @Schema(description = "Specific delivery address (overrides customer address)", example = "15 Special Location")
    private String specificAddress;
    
    @Schema(description = "Specific latitude (overrides customer location)", example = "38.7150")
    private Double specificLatitude;
    
    @Schema(description = "Specific longitude (overrides customer location)", example = "-9.1400")
    private Double specificLongitude;
    
    // Effective address (computed from customer or specific)
    @Schema(description = "Effective delivery address (computed)", example = "10 Commerce Plaza, Lisbon")
    private String effectiveAddress;
    
    @Schema(description = "Effective latitude (computed)", example = "38.7130")
    private Double effectiveLatitude;
    
    @Schema(description = "Effective longitude (computed)", example = "-9.1390")
    private Double effectiveLongitude;
    
    @NotNull(message = "Weight is required")
    @Positive(message = "Weight must be positive")
    @Schema(description = "Package weight in kilograms", example = "50.5", required = true)
    private Double weightKg;
    
    @NotNull(message = "Volume is required")
    @Positive(message = "Volume must be positive")
    @Schema(description = "Package volume in cubic meters", example = "1.2", required = true)
    private Double volumeM3;
    
    @Schema(description = "Preferred delivery time slot", example = "09:00-11:00")
    private String preferredTimeSlot;
    
    @Schema(description = "Delivery status", example = "PENDING")
    private DeliveryStatus status;
    
    @Schema(description = "Assigned tour ID", example = "1")
    private Long tourId;
    
    @Schema(description = "Sequence number in tour", example = "1")
    private Integer sequenceInTour;
}
