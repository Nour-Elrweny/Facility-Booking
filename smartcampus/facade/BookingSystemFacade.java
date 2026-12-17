package smartcampus.facade;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import smartcampus.Command.BookSlotCommand;
import smartcampus.Command.CancelBookingCommand;
import smartcampus.Command.CommandInvoker;
import smartcampus.Command.CompleteBookingCommand;
import smartcampus.decorator.Facility;
import smartcampus.model.Booking;
import smartcampus.model.TimeSlot;
import smartcampus.model.User;
import smartcampus.model.UserCategory;
import smartcampus.observer.AuditLogObserver;
import smartcampus.observer.BookingEventManager;
import smartcampus.observer.BookingEventType;
import smartcampus.observer.UserConfirmationNotifier;
import smartcampus.strategy.BookingPolicy;

/**
 * @author El-Noby
 */
public class BookingSystemFacade {
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, Facility> facilities = new HashMap<>();
    private final Map<String, Booking> bookings = new HashMap<>();
    private final BookingEventManager eventManager;
    private final CommandInvoker invoker;
    private final UserConfirmationNotifier userNotifier;
    private final AuditLogObserver auditLog;
    private BookingPolicy activePolicy;
    private int bookingCounter = 1;

    public BookingSystemFacade() {
        this.eventManager = new BookingEventManager();
        this.invoker = new CommandInvoker();
        this.userNotifier = new UserConfirmationNotifier(eventManager);
        this.auditLog = new AuditLogObserver(eventManager);
    }

    public void registerUser(String id, String name, UserCategory category) {
        if (users.containsKey(id)) {
            throw new IllegalArgumentException("User ID already exists: " + id);
        }
        users.put(id, new User(id, name, category));
    }

    //added by salsabil
    public User getUserById(String userId) {
        return users.get(userId);
    }
    //added by salsabil
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public void addFacility(Facility facility) {
        if (facility == null) {
            throw new IllegalArgumentException("Facility cannot be null.");
        }
        facilities.put(facility.getId(), facility);
    }

    public List<Facility> getAllFacilities() {
        return new ArrayList<>(facilities.values());
    }

    public List<TimeSlot> getAvailableSlots(String facilityId) {
        Facility facility = facilities.get(facilityId);
        if (facility == null) {
            throw new IllegalArgumentException("Facility not found: " + facilityId);
        }
        return facility.getFreeSlots();
    }

    public void setBookingPolicy(BookingPolicy policy) {
        this.activePolicy = policy;
    }

    public Booking bookFacility(String userId, String facilityId, TimeSlot slot, int attendees) {
        User user = users.get(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        Facility facility = facilities.get(facilityId);
        if (facility == null) {
            throw new IllegalArgumentException("Facility not found: " + facilityId);
        }
        if (slot == null) {
            throw new IllegalArgumentException("TimeSlot cannot be null.");
        }
        if (activePolicy != null && !activePolicy.isAllowed(userId, facilityId, slot, attendees)) {
            throw new IllegalStateException("Rejected by policy: " + activePolicy.getPolicyName());
        }
        if (attendees <= 0 || attendees > facility.getCapacity() || !facility.isSlotFree(slot)) {
            throw new IllegalStateException("Invalid attendees or slot is not free.");
        }

        String bookingId = "BK-" + (bookingCounter++);
        Booking booking = new Booking(bookingId, user, facility, slot, attendees);
        bookings.put(bookingId, booking);
        eventManager.notifyObservers(BookingEventType.CREATED, booking);
        return booking;
    }

    public boolean executeBookSlot(String userId, String facilityId, TimeSlot slot, int attendees, BookingPolicy policy) {
        BookSlotCommand cmd = new BookSlotCommand(this, userId, facilityId, slot, attendees, policy);
        return invoker.executeCommand(cmd);
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        CancelBookingCommand cmd = new CancelBookingCommand(this, bookingId);
        boolean ok = invoker.executeCommand(cmd);
        if (ok) {
            eventManager.notifyObservers(BookingEventType.CANCELLED, booking);
        }
        return ok;
    }

    public boolean completeBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        CompleteBookingCommand cmd = new CompleteBookingCommand(this, bookingId);
        boolean ok = invoker.executeCommand(cmd);
        if (ok) {
            eventManager.notifyObservers(BookingEventType.COMPLETED, booking);
        }
        return ok;
    }

    public Booking getBookingById(String bookingId) {
        return bookings.get(bookingId);
    }

    public List<Booking> getUserBookings(String userId) {
        if (!users.containsKey(userId)) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings.values()) {
            if (userId.equals(b.getUserId())) {
                result.add(b);
            }
        }
        return result;
    }

    public CommandInvoker getInvoker() {
        return invoker;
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