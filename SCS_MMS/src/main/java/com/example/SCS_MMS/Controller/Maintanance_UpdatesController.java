package com.example.SCS_MMS.Controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.SCS_MMS.Service.Maintanance_updatesService;

@RestController
public class Maintanance_UpdatesController {
    final private Maintanance_updatesService MaintananceService;

    public Maintanance_UpdatesController(Maintanance_updatesService maintananceService) {
        MaintananceService = maintananceService;
    }
    
}
