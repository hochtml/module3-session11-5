package Ex11_5;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Event> events = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập tên sự kiện: ");
                        String name = sc.nextLine();

                        System.out.print("Nhập thời gian bắt đầu (yyyy-MM-dd HH:mm): ");
                        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), formatter);

                        System.out.print("Nhập thời gian kết thúc (yyyy-MM-dd HH:mm): ");
                        LocalDateTime end = LocalDateTime.parse(sc.nextLine(), formatter);

                        if (end.isBefore(start)) {
                            System.out.println("Thời gian kết thúc phải sau thời gian bắt đầu!");
                        } else {
                            events.add(new Event(name, start, end));
                            System.out.println("Thêm sự kiện thành công!");
                        }

                    } catch (Exception e) {
                        System.out.println(" Lỗi định dạng thời gian! Nhập đúng dạng yyyy-MM-dd HH:mm");
                    }
                    break;

                case 2:
                    if (events.isEmpty()) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        System.out.println("=== Danh sách sự kiện ===");
                        for (Event e : events) {
                            e.display();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}