package com.winwin.dataapi.controller;

import com.winwin.dataapi.model.TransformRequest;
import com.winwin.dataapi.model.TransformResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransformController {

    @PostMapping("/transform")
    public TransformResponse transform(@RequestBody TransformRequest request) {
        String reversed = new StringBuilder(request.text()).reverse().toString();
        String result = reversed.toUpperCase();
        return new TransformResponse(result);
    }
}
