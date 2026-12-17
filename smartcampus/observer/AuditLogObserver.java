/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package smartcampus.observer;

import java.util.ArrayList;
import java.util.List;
import smartcampus.model.Booking;

/**
 *
 * @author El-Noby
 */


public class AuditLogObserver implements BookingObserver {
    private final BookingSubject subject;
    private final List<String> logs = new ArrayList<>();

    public AuditLogObserver(BookingSubject subject) {
        this.subject = subject;
        subscribe();
    }

    public void subscribe() {
        subject.registerObserver(this);
    }

    public void unsubscribe() {
        subject.removeObserver(this);
    }

    @Override
    public void onBookingEvent(BookingEventType eventType, Booking booking) {
        if (booking == null) return;
        String facilityId = (booking.getFacility() != null)
                ? booking.getFacility().getId()
                : booking.getFacilityId();
        String entry = "[Audit Log] Event: " + eventType
                + " | Booking: " + booking.getBookingId()
                + " | Facility: " + facilityId;
        logs.add(entry);
        System.out.println(entry);
    }

    public List<String> getLogs() {
        return logs;
    }
}