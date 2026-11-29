
package com.example.final_project_draft;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CateringDataFile implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<CateringBooking> cateringBookings;

    public CateringDataFile() {
        cateringBookings = new ArrayList<>();
    }

    public CateringDataFile(List<CateringBooking> cateringBookings) {
        this.cateringBookings = cateringBookings != null
                ? new ArrayList<>(cateringBookings)
                : new ArrayList<>();
    }

    public List<CateringBooking> getCateringBookings() {
        return cateringBookings;
    }

    public void setCateringBookings(List<CateringBooking> cateringBookings) {
        this.cateringBookings = cateringBookings != null
                ? new ArrayList<>(cateringBookings)
                : new ArrayList<>();
    }

    public void addBooking(CateringBooking booking) {
        if (booking != null) {
            cateringBookings.add(booking);
        }
    }

    public boolean removeBooking(CateringBooking booking) {
        return cateringBookings.remove(booking);
    }

    public int getBookingCount() {
        return cateringBookings.size();
    }
}

