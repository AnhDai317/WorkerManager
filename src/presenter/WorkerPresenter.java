package presenter;

import java.time.LocalDate;
import model.*;
import view.WorkerView;

public class WorkerPresenter {
    private final WorkerRepository repo;
    private final WorkerView view;

    public WorkerPresenter(WorkerRepository repo, WorkerView view) {
        this.repo = repo;
        this.view = view;
    }

    public void start() {
        while (true) {
            int choice = view.showMenu();
            switch (choice) {
                case 1 -> addWorker();
                case 2 -> changeSalary(SalaryStatus.INCREASE);
                case 3 -> changeSalary(SalaryStatus.DECREASE);
                case 4 -> view.showWorkers(repo.getSalaryHistories());
                case 5 -> {
                    System.out.println("Bye!");
                    return;
                }
            }
        }
    }

    // ========================= ADD WORKER =========================
    private void addWorker() {
        Worker w;

        while (true) {
            w = view.inputWorker();

            // Code validation
            if (isNullOrEmpty(w.getCode())) {
                view.showMessage("❌ Code (ID) cannot be null or empty!");
                continue;
            }

            if (repo.findWorker(w.getCode()) != null) {
                view.showMessage("❌ Code already exists in DB!");
                continue;
            }

            // Name validation
            if (isNullOrEmpty(w.getName())) {
                view.showMessage("❌ Name cannot be null or empty!");
                continue;
            }

            // Age validation
            if (w.getAge() < 18 || w.getAge() > 50) {
                view.showMessage("❌ Age must be in range 18 to 50!");
                continue;
            }

            // Salary validation
            if (w.getSalary() <= 0) {
                view.showMessage("❌ Salary must be greater than 0!");
                continue;
            }

            // Work location validation
            if (isNullOrEmpty(w.getWorkLocation())) {
                view.showMessage("❌ Work location cannot be empty!");
                continue;
            }

            // If all pass, break
            break;
        }

        repo.addWorker(w);
        view.showMessage("✅ Worker added successfully!");
    }

    // ========================= INCREASE / DECREASE SALARY
    // =========================
    private void changeSalary(SalaryStatus status) {
        Worker w = null;
        String code;
        double amount;

        // Input valid code
        while (true) {
            code = view.inputCode();
            if (isNullOrEmpty(code)) {
                view.showMessage("❌ Code (ID) cannot be null or empty!");
                continue;
            }
            w = repo.findWorker(code);
            if (w == null) {
                view.showMessage("❌ Worker with this code does not exist in DB!");
                continue;
            }
            break;
        }

        // Input valid amount
        while (true) {
            amount = view.inputSalaryAmount();
            if (amount <= 0) {
                view.showMessage("❌ Amount of money must be greater than 0!");
                continue;
            }
            break;
        }

        // Apply logic
        double oldSalary = w.getSalary();
        double newSalary = (status == SalaryStatus.INCREASE)
                ? oldSalary + amount
                : oldSalary - amount;

        if (newSalary < 0) {
            view.showMessage("❌ Salary cannot go below 0!");
            return;
        }

        w.setSalary(newSalary);
        repo.addSalaryHistory(new SalaryHistory(
                w.getCode(), w.getName(), newSalary, status, LocalDate.now()));

        view.showMessage("✔ Salary updated for " + w.getName() +
                ": " + oldSalary + " → " + newSalary);
    }

    // ========================= Helper =========================
    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
