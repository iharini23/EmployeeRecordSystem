package com.wipro.erms.entity;

public class PerformanceRecord {
    private String reviewId;
    private String employeeId;
    private String reviewPeriod;
    private double rating; 
    private String remarks;

    public PerformanceRecord(String reviewId, String employeeId, String reviewPeriod,
                             double rating, String remarks) {
        this.reviewId = reviewId;
        this.employeeId = employeeId;
        this.reviewPeriod = reviewPeriod;
        this.rating = rating;
        this.remarks = remarks;
    }

    public String getReviewId() { return reviewId; }
    public String getEmployeeId() { return employeeId; }
    public String getReviewPeriod() { return reviewPeriod; }
    public double getRating() { return rating; }
    public String getRemarks() { return remarks; }

    public void setRating(double rating) { this.rating = rating; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    @Override
    public String toString() {
        return String.format("PerformanceRecord[id=%s, emp=%s, period=%s, rating=%.2f, remarks=%s]",
                reviewId, employeeId, reviewPeriod, rating, remarks);
    }
}
