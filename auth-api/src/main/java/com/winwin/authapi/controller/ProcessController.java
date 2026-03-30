package com.winwin.authapi.controller;

import com.winwin.authapi.model.dto.ProcessRequest;
import com.winwin.authapi.service.ProcessService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProcessController {

    @Autowired
    private ProcessService processService;

    @PostMapping("/process")
    public Map<String, String> process(@Valid @RequestBody ProcessRequest processRequest) {
        String result = processService.process(processRequest.text());
        return Map.of("result", result);
    }
}
