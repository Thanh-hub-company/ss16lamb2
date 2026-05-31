package com.quanlysukien;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        EventManager manager = new EventManager();

        // ── Du lieu mau (dung thoi gian thuc de test trang thai) ──
        LocalDateTime now = LocalDateTime.now();

        // Su kien DA KET THUC (truoc hien tai)
        manager.addEvent(
            "Hoi nghi Java 2024",
            now.minusDays(10).withHour(8).withMinute(0),
            now.minusDays(10).withHour(17).withMinute(0)
        );

        // Su kien DANG XAY RA (bat dau truoc, ket thuc sau hien tai)
        manager.addEvent(
            "Khoa hoc Spring Boot",
            now.minusHours(2),
            now.plusHours(3)
        );

        // Su kien SAP TOI (sau hien tai)
        manager.addEvent(
            "Tech Summit 2025",
            now.plusDays(5).withHour(9).withMinute(0),
            now.plusDays(5).withHour(18).withMinute(0)
        );

        manager.addEvent(
            "Workshop Docker & K8s",
            now.plusDays(14).withHour(13).withMinute(30),
            now.plusDays(14).withHour(17).withMinute(30)
        );
        // ──────────────────────────────────────────────────────────

        Menu menu = new Menu(manager);
        menu.run();
    }
}
