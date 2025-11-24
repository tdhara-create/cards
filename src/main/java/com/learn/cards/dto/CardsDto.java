package com.learn.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;


@Data
@Schema(
        name = "Cards",
        description = "Schema to hold Card information"
)
public class CardsDto {
	
	@NotNull(message = "CardId can not be a null or empty")
    @Schema(
            description = "Card Id", example = "1"
    )
    private Long cardId;
	
	@NotEmpty(message = "CardNumber can not be a null or empty")
    @Pattern(regexp="(^$|[0-9]{16})",message = "CardNumber must be 16 digits")
    @Schema(
            description = "Card Number of VISA", example = "3454433243124562"
    )
    private String cardNumber;
	
	@Schema(
            description = "Mobile Number of the cardcustomer", example = "9345432123"
    )
	@NotEmpty(message = "MobileNumber can not be a null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotEmpty(message = "CardType can not be a null or empty")
    @Schema(
            description = "Card type", example = "VISA"
    )
    private String cardType;

    @NotNull(message = "TotalLimit can not be a null or empty")
    @Schema(
            description = "TotalLimit of Card", example = "500"
    )
    private Long totalLimit;
    
    @NotNull(message = "AmountUsed can not be a null or empty")
    @Schema(
            description = "AmountUsed of Card", example = "200"
    )
    private Long amountUsed;
    
    @NotNull(message = "AvailableAmount can not be a null or empty")
    @Schema(
            description = "AvailableAmount of Card", example = "300"
    )
    private Long availableAmount;
    
    

}
