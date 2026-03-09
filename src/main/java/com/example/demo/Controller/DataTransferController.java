package com.example.demo.Controller;

import com.example.demo.Service.DataTransferService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataTransferController {

    private final DataTransferService service;

    public DataTransferController(DataTransferService service) {
        this.service = service;
    }

    @GetMapping("/transfer")
    public String transfer(){

        service.transferData();

        return "Data Transfer Started Successfully";
    }
}