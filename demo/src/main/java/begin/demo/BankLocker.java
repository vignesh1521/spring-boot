package begin.demo;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BankLocker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String lockerNumber;
    private String customerName;
    private String lockerSize;
    private Double annualRent;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate allocationDate;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expiryDate;
    private String status;

    public BankLocker() {
    }

    @Override
    public String toString() {
        return "BankLocker [id=" + id + ", lockerNumber=" + lockerNumber + ", customerName=" + customerName
                + ", lockerSize=" + lockerSize + ", annualRent=" + annualRent + ", allocationDate=" + allocationDate
                + ", expirDate=" + expiryDate + ", status=" + status + "]";
    }

    public BankLocker(Integer id, String lockerNumber, String customerName, String lockerSize, Double annualRent,
            LocalDate allocationDate, LocalDate expiryDate, String status) {
        this.id = id;
        this.lockerNumber = lockerNumber;
        this.customerName = customerName;
        this.lockerSize = lockerSize;
        this.annualRent = annualRent;
        this.allocationDate = allocationDate;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLockerNumber() {
        return lockerNumber;
    }

    public void setLockerNumber(String lockerNumber) {
        this.lockerNumber = lockerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getLockerSize() {
        return lockerSize;
    }

    public void setLockerSize(String lockerSize) {
        this.lockerSize = lockerSize;
    }

    public Double getAnnualRent() {
        return annualRent;
    }

    public void setAnnualRent(Double annualRent) {
        this.annualRent = annualRent;
    }

    public LocalDate getAllocationDate() {
        return allocationDate;
    }

    public void setAllocationDate(LocalDate allocationDate) {
        this.allocationDate = allocationDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expirDate) {
        this.expiryDate = expirDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
