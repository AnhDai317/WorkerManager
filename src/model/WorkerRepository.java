package model;

import java.util.ArrayList;
import java.util.List;

public class WorkerRepository {
    private final List<Worker> workers = new ArrayList<>();
    private final List<SalaryHistory> salaryHistories = new ArrayList<>();

    public boolean addWorker(Worker w) {
        for (Worker wk : workers) {
            if (wk.getCode().equalsIgnoreCase(w.getCode())) {
                return false; // duplicate code
            }
        }
        workers.add(w);
        return true;
    }

    public Worker findWorker(String code) {
        for (Worker w : workers) {
            if (w.getCode().equalsIgnoreCase(code)) {
                return w;
            }
        }
        return null;
    }

    public void addSalaryHistory(SalaryHistory history) {
        salaryHistories.add(history);
    }

    public List<SalaryHistory> getSalaryHistories() {
        return salaryHistories;
    }

    public List<Worker> getAllWorkers() {
        return workers;
    }
}
