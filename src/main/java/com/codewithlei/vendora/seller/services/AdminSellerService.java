package com.codewithlei.vendora.seller.services;


import com.codewithlei.vendora.common.email.dto.SellerApprovalEmailEvent;
import com.codewithlei.vendora.common.validation.UserValidation;
import com.codewithlei.vendora.seller.SellerCounts;
import com.codewithlei.vendora.seller.SellerProfileEntity;
import com.codewithlei.vendora.seller.SellerRepository;
import com.codewithlei.vendora.seller.dto.adminData.ResponseAdminInfoDTO;
import com.codewithlei.vendora.seller.dto.sellerData.ResponseSellerDataDTO;
import com.codewithlei.vendora.seller.enums.SellerStatus;
import com.codewithlei.vendora.seller.exception.InvalidSellerStatusException;
import com.codewithlei.vendora.seller.exception.SellerProfileNotFound;
import com.codewithlei.vendora.users.UserEntity;
import com.codewithlei.vendora.users.UserRepository;
import com.codewithlei.vendora.users.enums.Role;
import com.codewithlei.vendora.users.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class AdminSellerService {
    private final SellerRepository sellerRepository;
    private final UserRepository userRepository;
    private final UserValidation userValidation;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(readOnly = true)
    public ResponseAdminInfoDTO viewCurrentLoginAdmin(String email){

        UserEntity admin = userRepository.findByEmail(email)
                .orElseThrow(UserNotFoundException::new);

        userValidation.validateRole(admin , Role.ADMIN);

        return ResponseAdminInfoDTO.builder()
                .name(ResponseAdminInfoDTO.concatName(admin.getFirstname() , admin.getLastname()))
                .email(admin.getEmail())
                .build();
    }

    @Transactional(rollbackFor = Exception.class)
    public void approve(Long id){
        SellerProfileEntity seller = sellerRepository.findById(id)
                .orElseThrow(SellerProfileNotFound::new);

        if(seller.getSellerStatus() != SellerStatus.PENDING){
            throw new InvalidSellerStatusException();
        }

        seller.approve();
        seller.getUser().promoteToSeller();
        eventPublisher.publishEvent(new SellerApprovalEmailEvent(seller.getUser().getFirstname(),
                                                                 seller.getUser().getLastname(),
                                                                 seller.getEmail(),
                                                                 seller.getShopName()));
    }

    public ResponseSellerDataDTO viewBySellerById(Long id){
        return sellerRepository.findById(id)
                .map(data -> ResponseSellerDataDTO.builder()
                        .id(data.getId())
                        .shopPfp(data.getShopPfp())
                        .shopName(data.getShopName())
                        .email(data.getEmail())
                        .phoneNumber((data.getPhoneNumber()))
                        .description(data.getDescription())
                        .sellerStatus(data.getSellerStatus())
                        .websiteLink(data.getWebsiteLink())
                        .sellerCategory(data.getSellerCategory())
                        .createdAt(data.getCreatedAt())
                        .build())
                .orElseThrow(SellerProfileNotFound::new);
    }

    public Page<ResponseSellerDataDTO> viewApplicationBySellerStatus(Pageable pageable , SellerStatus filter){
        return sellerRepository.findBySellerStatusOrderByCreatedAtDesc(filter , pageable)
                .map(data -> ResponseSellerDataDTO.builder()
                        .id(data.getId())
                        .shopPfp(data.getShopPfp())
                        .shopName(data.getShopName())
                        .email(data.getEmail())
                        .description(data.getDescription())
                        .sellerStatus(data.getSellerStatus())
                        .createdAt(data.getCreatedAt())
                        .sellerCategory(data.getSellerCategory())
                        .websiteLink(data.getWebsiteLink())
                        .build()
                );
    }

    @Transactional(rollbackFor = Exception.class)
    public void reject(Long id){
        SellerProfileEntity seller = sellerRepository.findById(id)
                .orElseThrow(SellerProfileNotFound::new);

        if(seller.getSellerStatus() != SellerStatus.PENDING){
            throw new InvalidSellerStatusException("Only customers that are have PENDING status can be rejected.");
        }
        seller.rejected();
    }
    @Transactional(readOnly = true)
    public Map<SellerStatus , Long> countApplicationBySellerStatus(){
        Map<SellerStatus , Long > counts = new EnumMap<>(SellerStatus.class);

        for(SellerStatus status : SellerStatus.values()){
            counts.put(status , 0L);
        }

        for (SellerCounts row : sellerRepository.countByStatus()) {
            counts.put(row.getSellerStatus() , row.getTotal());
        }

        return counts;
    }


    @Transactional(rollbackFor = Exception.class)
    public void suspend(Long id){
        SellerProfileEntity seller = sellerRepository.findById(id)
                .orElseThrow(SellerProfileNotFound::new);

        if(seller.getSellerStatus() != SellerStatus.APPROVED){
            throw new InvalidSellerStatusException("Only customers that are have APPROVED status can be suspended.");
        }
        seller.suspend();
    }
}
