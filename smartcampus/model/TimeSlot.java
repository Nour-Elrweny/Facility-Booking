package smartcampus.model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class TimeSlot {
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String rawDate;
    private final String rawStart;
    private final String rawEnd;
    private boolean available = true;

    private static int counter = 1;
    private final String id = "S" + counter++;

    public String getId() {
        return id;
    }

    public TimeSlot(LocalDate date, LocalTime startTime, LocalTime endTime) {
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time.");
        }
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.rawDate = date.toString();
        this.rawStart = startTime.toString();
        this.rawEnd = endTime.toString();
    }

    public TimeSlot(String date, String start, String end) {
        this.rawDate = date;
        this.rawStart = start;
        this.rawEnd = end;
        this.date = parseDateSafe(date);
        this.startTime = parseTimeSafe(start);
        this.endTime = parseTimeSafe(end);
    }

    private static LocalDate parseDateSafe(String value) {
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static LocalTime parseTimeSafe(String value) {
        try {
            return LocalTime.parse(value);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isBooked() {
        return !available;
    }

    public void setBooked(boolean booked) {
        this.available = !booked;
    }

    public double getDurationHours() {
        if (startTime != null && endTime != null) {
            return Duration.between(startTime, endTime).toMinutes() / 60.0;
        }
        return 1.0;
    }

    public boolean overlapsWith(TimeSlot other) {
        if (other == null) {
            return false;
        }
        if (this.date != null && other.date != null && this.startTime != null && other.startTime != null) {
            if (!this.date.equals(other.date)) {
                return false;
            }
            return this.startTime.isBefore(other.endTime) && this.endTime.isAfter(other.startTime);
        }
        return this.rawDate.equals(other.rawDate)
                && this.rawStart.equals(other.rawStart)
                && this.rawEnd.equals(other.rawEnd);
    }

    @Override
    public String toString() {
        return id + " - " + rawDate + " [" + rawStart + "-" + rawEnd + "]";
    }
}