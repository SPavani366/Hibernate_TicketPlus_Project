package com.jspiders.dto;

import com.jspiders.enums.ShowStatus;

import java.time.LocalDate;

public class ShowDto {
    private LocalDate showTime;
    private LocalDate endDate;
    private ShowStatus showStatus;
    public LocalDate getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDate showTime) {
        this.showTime = showTime;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public ShowStatus getShowStatus() {
        return showStatus;
    }

    public void setShowStatus(ShowStatus showStatus) {
        this.showStatus = showStatus;
    }

}
