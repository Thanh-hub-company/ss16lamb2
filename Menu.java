package com.quanlysukien;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Menu {

    private final EventManager manager;
    private final Scanner sc;

    public Menu(EventManager manager) {
        this.manager = manager;
        this.sc = new Scanner(System.in);
    }

    // ============================================================
    //  Vong lap chinh
    // ============================================================
    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Nhap lua chon");
            System.out.println();

            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> handleDelete();
                case 3 -> handleUpdate();
                case 4 -> manager.showAll();
                case 5 -> handleCheckStatus();
                case 6 -> handleFilterStatus();
                case 0 -> {
                    System.out.println("  Tam biet! Hen gap lai.");
                    sc.close();
                    return;
                }
                default -> System.out.println("  ✘ Lua chon khong hop le (0 - 6)!");
            }
        }
    }

    // ============================================================
    //  1. Them su kien
    // ============================================================
    private void handleAdd() {
        System.out.print("  Ten su kien  : ");
        String name = sc.nextLine().trim();

        LocalDateTime start = readDateTime("  Thoi gian bat dau (dd/MM/yyyy HH:mm)");
        if (start == null) return;

        LocalDateTime end = readDateTime("  Thoi gian ket thuc (dd/MM/yyyy HH:mm)");
        if (end == null) return;

        manager.addEvent(name, start, end);
    }

    // ============================================================
    //  2. Xoa su kien
    // ============================================================
    private void handleDelete() {
        int id = readInt("  ID su kien can xoa");
        manager.deleteEvent(id);
    }

    // ============================================================
    //  3. Sua su kien
    // ============================================================
    private void handleUpdate() {
        int id = readInt("  ID su kien can sua");

        System.out.print("  Ten moi      : ");
        String newName = sc.nextLine().trim();

        LocalDateTime newStart = readDateTime("  Thoi gian bat dau moi (dd/MM/yyyy HH:mm)");
        if (newStart == null) return;

        LocalDateTime newEnd = readDateTime("  Thoi gian ket thuc moi (dd/MM/yyyy HH:mm)");
        if (newEnd == null) return;

        manager.updateEvent(id, newName, newStart, newEnd);
    }

    // ============================================================
    //  5. Kiem tra trang thai su kien
    // ============================================================
    private void handleCheckStatus() {
        int id = readInt("  ID su kien can kiem tra");
        manager.checkStatus(id);
    }

    // ============================================================
    //  6. Loc theo trang thai
    // ============================================================
    private void handleFilterStatus() {
        System.out.println("  Chon trang thai:");
        System.out.println("    1. Sap toi");
        System.out.println("    2. Dang xay ra");
        System.out.println("    3. Da ket thuc");
        int choice = readInt("  Lua chon");

        Event.Status status = switch (choice) {
            case 1 -> Event.Status.UPCOMING;
            case 2 -> Event.Status.ONGOING;
            case 3 -> Event.Status.FINISHED;
            default -> null;
        };

        if (status == null) { System.out.println("  ✘ Lua chon khong hop le!"); return; }
        manager.showByStatus(status);
    }

    // ============================================================
    //  Tien ich nhap lieu
    // ============================================================

    /**
     * Doc LocalDateTime tu ban phim.
     * Xu ly ngoai le DateTimeParseException neu nguoi dung nhap sai dinh dang.
     * Cho phep thu lai toi da 3 lan.
     */
    private LocalDateTime readDateTime(String prompt) {
        int attempt = 0;
        while (attempt < 3) {
            System.out.print(prompt + " : ");
            String input = sc.nextLine().trim();
            try {
                // ── Day la noi xu ly ngoai le DateTimeParseException ──
                return LocalDateTime.parse(input, Event.FORMATTER);
            } catch (DateTimeParseException e) {
                attempt++;
                System.out.println("  ✘ Dinh dang sai! Yeu cau: dd/MM/yyyy HH:mm");
                System.out.println("    Vi du: 25/12/2025 09:00");
                if (attempt < 3) {
                    System.out.println("    Thu lai lan " + (attempt + 1) + "/3...");
                }
            }
        }
        System.out.println("  ✘ Nhap sai qua 3 lan. Quay lai menu chinh.");
        return null;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt + " : ");
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ✘ Vui long nhap so nguyen hop le!");
            }
        }
    }

    // ============================================================
    //  In menu
    // ============================================================
    private void printMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║      QUAN LY SU KIEN — MENU CHINH       ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Them su kien                        ║");
        System.out.println("║  2. Xoa su kien                         ║");
        System.out.println("║  3. Sua su kien                         ║");
        System.out.println("║  4. Hien thi tat ca su kien             ║");
        System.out.println("║  5. Kiem tra trang thai su kien         ║");
        System.out.println("║  6. Loc su kien theo trang thai         ║");
        System.out.println("║  0. Thoat                               ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
