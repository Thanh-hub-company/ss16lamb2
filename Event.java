package com.quanlysukien;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {

    // ── Constants ────────────────────────────────────────────────
    public static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // ── Fields ───────────────────────────────────────────────────
    private static int counter = 1;

    private final int    id;
    private       String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    // ── Constructor ──────────────────────────────────────────────
    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.id        = counter++;
        this.name      = name;
        this.startDate = startDate;
        this.endDate   = endDate;
    }

    // ── Getters / Setters ────────────────────────────────────────
    public int            getId()        { return id; }
    public String         getName()      { return name; }
    public LocalDateTime  getStartDate() { return startDate; }
    public LocalDateTime  getEndDate()   { return endDate; }

    public void setName(String name)              { this.name = name; }
    public void setStartDate(LocalDateTime start) { this.startDate = start; }
    public void setEndDate(LocalDateTime end)     { this.endDate   = end; }

    // ── Trang thai su kien ───────────────────────────────────────
    public enum Status { UPCOMING, ONGOING, FINISHED }

    public Status getStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(startDate))  return Status.UPCOMING;
        if (now.isAfter(endDate))     return Status.FINISHED;
        return Status.ONGOING;
    }

    public String getStatusLabel() {
        return switch (getStatus()) {
            case UPCOMING -> "[SAP TOI ]";
            case ONGOING  -> "[DANG XAY RA]";
            case FINISHED -> "[DA KET THUC]";
        };
    }

    // ── toString ─────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "| %-3d | %-22s | %-16s | %-16s | %s |",
            id,
            name,
            startDate.format(FORMATTER),
            endDate.format(FORMATTER),
            getStatusLabel()
        );
    }
}
