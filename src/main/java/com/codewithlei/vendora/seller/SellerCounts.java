package com.codewithlei.vendora.seller;

import com.codewithlei.vendora.seller.enums.SellerStatus;

public interface SellerCounts {
    SellerStatus getSellerStatus();
    Long getTotal();
}
