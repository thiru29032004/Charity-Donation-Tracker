package com.example.donationtracker1.service;

import com.example.donationtracker1.model.Cause;
import com.example.donationtracker1.repository.CauseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CauseService {

    @Autowired
    private CauseRepository causeRepository;

    public List<Cause> getAllCauses() {
        return causeRepository.findAll();
    }

    public Cause addCause(Cause cause) {
        return causeRepository.save(cause);
    }

    public void deleteCause(Long id) {
        causeRepository.deleteById(id);
    }
}
