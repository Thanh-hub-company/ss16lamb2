package com.quanlysukien;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EventManager {

    private final List<Event> events = new ArrayList<>();

    // ============================================================
    //  1. THEM SU KIEN
    // ============================================================
    public void addEvent(String name, LocalDateTime start, LocalDateTime end) {
        if (!end.isAfter(start)) {
            System.out.println("  ✘ Thoi gian ket thuc phai sau thoi gian bat dau!");
            return;
        }
        events.add(new Event(name, start, end));
        System.out.println("  ✔ Da them su kien: [" + name + "]");
    }

    // ============================================================
    //  2. XOA SU KIEN
    // ============================================================
    public void deleteEvent(int id) {
        boolean removed = events.removeIf(e -> e.getId() == id);
        if (removed) System.out.println("  ✔ Da xoa su kien ID = " + id);
        else         System.out.println("  ✘ Khong tim thay su kien ID = " + id);
    }

    // ============================================================
    //  3. SUA SU KIEN
    // ============================================================
    public Event findById(int id) {
        return events.stream()
                     .filter(e -> e.getId() == id)
                     .findFirst()
                     .orElse(null);
    }

    public void updateEvent(int id, String newName,
                            LocalDateTime newStart, LocalDateTime newEnd) {
        Event e = findById(id);
        if (e == null) { System.out.println("  ✘ Khong tim thay su kien ID = " + id); return; }
        if (!newEnd.isAfter(newStart)) { System.out.println("  ✘ Thoi gian khong hop le!"); return; }
        e.setName(newName);
        e.setStartDate(newStart);
        e.setEndDate(newEnd);
        System.out.println("  ✔ Da cap nhat su kien ID = " + id);
    }

    // ============================================================
    //  4. HIEN THI TOAN BO
    // ============================================================
    public void showAll() {
        if (events.isEmpty()) { System.out.println("  (Danh sach trong)"); return; }

        List<Event> sorted = events.stream()
            .sorted(Comparator.comparing(Event::getStartDate))
            .collect(Collectors.toList());

        printHeader();
        sorted.forEach(e -> System.out.println(e));
        printFooter();
        System.out.println("  Tong so su kien: " + events.size());
    }

    // ============================================================
    //  5. LOC THEO TRANG THAI
    // ============================================================
    public void showByStatus(Event.Status status) {
        List<Event> filtered = events.stream()
            .filter(e -> e.getStatus() == status)
            .sorted(Comparator.comparing(Event::getStartDate))
            .collect(Collectors.toList());

        String label = switch (status) {
            case UPCOMING -> "SAP TOI";
            case ONGOING  -> "DANG XAY RA";
            case FINISHED -> "DA KET THUC";
        };

        if (filtered.isEmpty()) {
            System.out.println("  Khong co su kien nao [" + label + "]");
            return;
        }
        System.out.println("  Su kien [" + label + "]:");
        printHeader();
        filtered.forEach(e -> System.out.println(e));
        printFooter();
    }

    // ============================================================
    //  6. KIEM TRA SU KIEN THEO ID
    // ============================================================
    public void checkStatus(int id) {
        Event e = findById(id);
        if (e == null) { System.out.println("  ✘ Khong tim thay su kien ID = " + id); return; }

        System.out.println("  Ten su kien : " + e.getName());
        System.out.println("  Bat dau     : " + e.getStartDate().format(Event.FORMATTER));
        System.out.println("  Ket thuc    : " + e.getEndDate().format(Event.FORMATTER));
        System.out.println("  Trang thai  : " + e.getStatusLabel());
    }

    // ============================================================
    //  Tien ich in bang
    // ============================================================
    private void printHeader() {
        System.out.println("+-----+------------------------+------------------+------------------+----------------+");
        System.out.println("| ID  | Ten su kien            | Bat dau          | Ket thuc         | Trang thai     |");
        System.out.println("+-----+------------------------+------------------+------------------+----------------+");
    }

    private void printFooter() {
        System.out.println("+-----+------------------------+------------------+------------------+----------------+");
    }
}
