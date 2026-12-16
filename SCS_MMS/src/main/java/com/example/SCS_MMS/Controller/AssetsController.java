package com.example.SCS_MMS.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.SCS_MMS.Service.AssetsService;

@RestController
public class AssetsController {
    final private AssetsService assetsService;

    public AssetsController(AssetsService assetsService) {
        this.assetsService = assetsService;
    }
    
}
