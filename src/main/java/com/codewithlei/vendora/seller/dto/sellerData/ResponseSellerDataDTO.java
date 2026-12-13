package com.codewithlei.vendora.seller.dto.sellerData;

import com.codewithlei.vendora.seller.enums.SellerCategory;
import com.codewithlei.vendora.seller.enums.SellerStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResponseSellerDataDTO {
    private Long id;
    private String shopPfp;
    private String shopName;
    private String email;
    private String phoneNumber;
    private String description;
    private SellerStatus sellerStatus;
    private SellerCategory sellerCategory;
    private String websiteLink;
    private LocalDateTime createdAt;
}
