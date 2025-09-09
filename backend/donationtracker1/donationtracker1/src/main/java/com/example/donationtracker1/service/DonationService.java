package com.example.donationtracker1.service;

import com.example.donationtracker1.model.Donation;
import com.example.donationtracker1.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    public Donation addDonation(Donation donation) {
        return donationRepository.save(donation);
    }
}
