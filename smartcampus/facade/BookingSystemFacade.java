package facade;

import command.*;
import common.BookingException;
import java.util.List;
import model.*;
import observer.*;
import strategy.*;

/**
 *
 * @author El-Noby
 */
public class BookingSystemFacade {
    private final CampusRepository repository;
    private final PolicyEngine policyEngine;
    private final BookingEventManager eventManager;
    private final CommandInvoker invoker;
    private final UserConfirmationNotifier userNotifier;
    private final AuditLogObserver auditLog;

    public BookingSystemFacade() {
        this.repository = new CampusRepository();
        this.policyEngine = new PolicyEngine(new StandardBookingPolicy());
        this.eventManager = new BookingEventManager();
        this.invoker = new CommandInvoker();

        // Observers register themselves automatically in their constructors
        this.userNotifier = new UserConfirmationNotifier(eventManager);
        this.auditLog = new AuditLogObserver(eventManager);

        this.repository.loadSampleData();
    }

    public void registerUser(String id, String name, UserRole role) {
        if (repository.findUserById(id) != null) {
            throw new BookingException("User ID already exists: " + id);
        }
        repository.addUser(new User(id, name, role));
    }

    public List<Facility> getAllFacilities() {
        return repository.getAllFacilities();
    }

    public List<TimeSlot> getAvailableSlots(String facilityId) {
        Facility facility = repository.findFacilityById(facilityId);
        if (facility == null) {
            throw new BookingException("Facility not found: " + facilityId);
        }
        return facility.getAvailableSlots();
    }

    public void setBookingPolicy(BookingPolicy policy) {
        policyEngine.setPolicy(policy);
    }

    public void bookFacility(String userId, String facilityId, String slotId, int attendees) {
        User user = repository.findUserById(userId);
        if (user == null) throw new BookingException("User not found: " + userId);

        Facility facility = repository.findFacilityById(facilityId);
        if (facility == null) throw new BookingException("Facility not found: " + facilityId);

        TimeSlot targetSlot = null;
        for (TimeSlot slot : facility.getTimeSlots()) {
            if (slot.getId().equals(slotId)) {
                targetSlot = slot;
                break;
            }
        }
        if (targetSlot == null) throw new BookingException("TimeSlot not found: " + slotId);

        BookingCommand cmd = new CreateBookingCommand(
                repository, policyEngine, eventManager, user, facility, targetSlot, attendees);
        invoker.executeCommand(cmd);
    }

    public void cancelBooking(String bookingId) {
        BookingCommand cmd = new CancelBookingCommand(repository, eventManager, bookingId);
        invoker.executeCommand(cmd);
    }

    public void completeBooking(String bookingId) {
        BookingCommand cmd = new CompleteBookingCommand(repository, eventManager, bookingId);
        invoker.executeCommand(cmd);
    }

    public List<Booking> getUserBookings(String userId) {
        if (repository.findUserById(userId) == null) {
            throw new BookingException("User not found: " + userId);
        }
        return repository.getBookingsByUser(userId);
    }

    public BookingEventManager getEventManager() {
        return eventManager;
    }

    public UserConfirmationNotifier getUserNotifier() {
        return userNotifier;
    }

    public List<String> getAuditLogs() {
        return auditLog.getLogs();
    }
}