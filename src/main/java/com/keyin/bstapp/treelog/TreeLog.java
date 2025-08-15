package com.keyin.bstapp.treelog;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class TreeLog {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private String inputNumbersCsv;

    @Lob
    private String bstJson;

    @Lob
    private String balancedBstJson;

    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public String getInputNumbersCsv() { return inputNumbersCsv; }
    public void setInputNumbersCsv(String inputNumbersCsv) { this.inputNumbersCsv = inputNumbersCsv; }
    public String getBstJson() { return bstJson; }
    public void setBstJson(String bstJson) { this.bstJson = bstJson; }
    public String getBalancedBstJson() { return balancedBstJson; }
    public void setBalancedBstJson(String balancedBstJson) { this.balancedBstJson = balancedBstJson; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
