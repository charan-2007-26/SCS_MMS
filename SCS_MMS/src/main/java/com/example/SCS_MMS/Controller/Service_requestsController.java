package com.example.SCS_MMS.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.SCS_MMS.Service.Service_requestsService;

@RestController
public class Service_requestsController {
final private Service_requestsService service_requestsService;

public Service_requestsController(Service_requestsService service_requestsService) {
    this.service_requestsService = service_requestsService;
}
   
}
