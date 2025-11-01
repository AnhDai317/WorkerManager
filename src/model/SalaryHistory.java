package model;

import java.time.LocalDate;

public class SalaryHistory {
    private String code;
    private String name;
    private double salary;
    private SalaryStatus status;
    private LocalDate date;

    public SalaryHistory(String code, String name, double salary, SalaryStatus status, LocalDate date) {
        this.code = code;
        this.name = name;
        this.salary = salary;
        this.status = status;
        this.date = date;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-20s %-10.2f %-10s %-15s",
                code, name, salary, status, date);
    }
}
