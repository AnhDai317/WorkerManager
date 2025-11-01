package view;

import java.util.Scanner;
import java.util.List;
import model.Worker;
import model.SalaryHistory;

public class WorkerView {
    private final Scanner sc = new Scanner(System.in);

    // Hiển thị menu
    public int showMenu() {
        System.out.println("========== Worker Management ==========");
        System.out.println("1. Add Worker");
        System.out.println("2. Increase salary");
        System.out.println("3. Decrease salary");
        System.out.println("4. Display Information Salary");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
        while (true) {
            try {
                int choice = Integer.parseInt(sc.nextLine());
                if (choice >= 1 && choice <= 5)
                    return choice;
            } catch (NumberFormatException e) {
            }
            System.out.print("❌ Invalid choice! Please enter 1–5: ");
        }
    }

    // 🔹 Hàm nhập Worker có vòng lặp kiểm tra rỗng ngay trong View
    public Worker inputWorker() {
        String code = inputNonEmpty("Enter Code: ");
        String name = inputNonEmpty("Enter Name: ");
        int age = inputInt("Enter Age: ");
        double salary = inputDouble("Enter Salary: ");
        String location = inputNonEmpty("Enter Work Location: ");

        return new Worker(code, name, age, salary, location);
    }

    // Nhập code (dùng cho tăng/giảm lương)
    public String inputCode() {
        return inputNonEmpty("Enter Code: ");
    }

    // Nhập số tiền tăng/giảm
    public double inputSalaryAmount() {
        return inputDouble("Enter amount: ");
    }

    // Hiển thị thông báo
    public void showMessage(String msg) {
        System.out.println(msg);
    }

    // Hiển thị danh sách
    public void showWorkers(List<SalaryHistory> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("⚠ No salary change history!");
            return;
        }
        System.out.println("----- Salary History -----");
        System.out.printf("%-10s %-20s %-10s %-10s %-15s\n",
                "Code", "Name", "Salary", "Status", "Date");
        for (SalaryHistory s : list) {
            System.out.println(s);
        }
    }

    // ========== INPUT HELPERS ==========

    // Chuỗi không rỗng
    private String inputNonEmpty(String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (!input.isEmpty())
                return input;
            System.out.println("❌ This field cannot be empty!");
        }
    }

    // Nhập int
    private int inputInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid integer!");
            }
        }
    }

    // Nhập double
    private double inputDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }
}
