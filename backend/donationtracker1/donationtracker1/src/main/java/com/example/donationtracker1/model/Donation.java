package com.example.donationtracker1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "donations")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cause;   // Cause title
    private String donor;   // Donor username
    private int amount;
    private String receiptNo;

    public Donation() {}

    public Donation(Long id, String cause, String donor, int amount, String receiptNo) {
        this.id = id;
        this.cause = cause;
        this.donor = donor;
        this.amount = amount;
        this.receiptNo = receiptNo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCause() { return cause; }
    public void setCause(String cause) { this.cause = cause; }

    public String getDonor() { return donor; }
    public void setDonor(String donor) { this.donor = donor; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public String getReceiptNo() { return receiptNo; }
    public void setReceiptNo(String receiptNo) { this.receiptNo = receiptNo; }
}
