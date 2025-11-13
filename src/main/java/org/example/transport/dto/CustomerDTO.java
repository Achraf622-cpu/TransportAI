package org.example.transport.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Customer entity for deliveries")
public class CustomerDTO {
    @Schema(description = "Customer ID", example = "1")
    private Long id;
    
    @NotBlank(message = "Customer name is required")
    @Schema(description = "Customer name", example = "Customer A - Downtown", required = true)
    private String name;
    
    @NotBlank(message = "Address is required")
    @Schema(description = "Delivery address", example = "10 Commerce Plaza, Lisbon", required = true)
    private String address;
    
    @NotNull(message = "Latitude is required")
    @Schema(description = "Address latitude", example = "38.7130", required = true)
    private Double latitude;
    
    @NotNull(message = "Longitude is required")
    @Schema(description = "Address longitude", example = "-9.1390", required = true)
    private Double longitude;
    
    @Schema(description = "Preferred delivery time slot", example = "09:00-11:00")
    private String preferredTimeSlot;
    
    @Schema(description = "Contact phone", example = "+351 21 123 4567")
    private String phone;
    
    @Email(message = "Invalid email format")
    @Schema(description = "Contact email", example = "customer.a@example.com")
    private String email;
    
    @Schema(description = "Customer active status", example = "true")
    private Boolean active;
}
