package com.codewithlei.vendora.seller.controllers;

import com.codewithlei.vendora.seller.dto.adminData.ResponseAdminInfoDTO;
import com.codewithlei.vendora.seller.dto.sellerData.ResponseSellerDataDTO;
import com.codewithlei.vendora.seller.enums.SellerStatus;
import com.codewithlei.vendora.seller.services.AdminSellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminSellerController {
    private final AdminSellerService adminSellerService;

    @GetMapping("/info")
    public ResponseAdminInfoDTO viewCurrentLoginAdmin(Authentication authentication){
        String admin = authentication.getName();
        return adminSellerService.viewCurrentLoginAdmin(admin);
    }

    @PatchMapping("/seller/{id}/approve")
    public ResponseEntity<Map<String , String>> approve(@PathVariable("id") Long id){
       adminSellerService.approve(id);
       return ResponseEntity.ok(Map.of("message" , "Successfully promoted to seller!"));
    }

    @GetMapping("/seller/{id}")
    public ResponseSellerDataDTO viewBySellerById(@PathVariable("id") Long id){
        return adminSellerService.viewBySellerById(id);
    }

    @GetMapping("/seller")
    public Page<ResponseSellerDataDTO> viewApplicationBySellerStatus(@RequestParam(defaultValue = "PENDING") SellerStatus filter ,
                                                                     @RequestParam(defaultValue = "0") int page,
                                                                     @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page , size);
        return adminSellerService.viewApplicationBySellerStatus(pageable , filter);
    }

    @GetMapping("/seller/count")
    public ResponseEntity<Map<SellerStatus , Long>> countApplicationBySellerStatus(){
        return ResponseEntity.ok(adminSellerService.countApplicationBySellerStatus());
    }

    @PatchMapping("/seller/{id}/reject")
    public ResponseEntity<Map<String , String>> reject(@PathVariable("id") Long id){
        adminSellerService.reject(id);
        return ResponseEntity.ok(Map.of("message" , "Seller profile has been successfully rejected."));
    }

    @PatchMapping("/seller/{id}/suspend")
    public ResponseEntity<Map<String , String>> suspend(@PathVariable("id") Long id){
        adminSellerService.suspend(id);
        return ResponseEntity.ok(Map.of("message" , "Seller profile has been successfully suspended."));
    }

}
