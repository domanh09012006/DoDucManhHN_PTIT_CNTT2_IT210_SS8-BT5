package org.example.bt5.dto;

import org.example.bt5.annotation.ValidDateRange;
import org.example.bt5.annotation.ValidPriceRatio;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@ValidPriceRatio
@ValidDateRange
public class TourDto {

    @NotBlank(message = "Ma tour khong duoc de trong")
    @Pattern(regexp = "^(VN|INT)_\\d{5}$", message = "Ma tour sai dinh dang")
    private String tourCode;

    @NotNull(message = "Gia nguoi lon khong duoc de trong")
    @Positive(message = "Gia phai lon hon 0")
    private Long adultPrice;

    @NotNull(message = "Gia tre em khong duoc de trong")
    @Positive(message = "Gia phai lon hon 0")
    private Long childPrice;

    @NotNull(message = "Ngay khoi hanh khong duoc de trong")
    @FutureOrPresent(message = "Ngay khoi hanh phai tu hom nay tro di")
    private LocalDate startDate;

    @NotNull(message = "Ngay ket thuc khong duoc de trong")
    private LocalDate endDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Long getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Long adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Long getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Long childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}