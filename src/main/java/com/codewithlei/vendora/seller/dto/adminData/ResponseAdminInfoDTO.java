package com.codewithlei.vendora.seller.dto.adminData;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseAdminInfoDTO {
    private String name;
    private String email;

    public static String concatName(String firstname , String lastname){
        return firstname + " " + lastname;
    }
}
