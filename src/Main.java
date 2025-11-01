import model.WorkerRepository;
import presenter.WorkerPresenter;
import view.WorkerView;

public class Main {
    public static void main(String[] args) {
        WorkerRepository repo = new WorkerRepository();
        WorkerView view = new WorkerView();
        WorkerPresenter presenter = new WorkerPresenter(repo, view);
        presenter.start();
    }
}
