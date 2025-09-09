package com.example.donationtracker1.controller;

import com.example.donationtracker1.model.Cause;
import com.example.donationtracker1.service.CauseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/causes")
@CrossOrigin(origins = "http://localhost:3000")
public class CauseController {

    @Autowired
    private CauseService causeService;

    @GetMapping
    public List<Cause> getAllCauses() {
        return causeService.getAllCauses();
    }

    @PostMapping
    public Cause addCause(@RequestBody Cause cause) {
        return causeService.addCause(cause);
    }

    @DeleteMapping("/{id}")
    public void deleteCause(@PathVariable Long id) {
        causeService.deleteCause(id);
    }
}
