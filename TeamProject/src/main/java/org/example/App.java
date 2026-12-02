package org.example;

import data_access.InMemoryTrashDataAccess;
import entity.Task;
import interface_adapters.trash.TrashController;
import interface_adapters.trash.TrashPresenter;
import interface_adapters.trash.TrashViewModel;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import use_case.trash.TrashDataAccessInterface;
import use_case.trash.TrashInteractor;
import view.trash.TrashView;

public class App {
    private static final String GROUP_ID = "group-1";

    public static void main(String[] args) {
        TrashDataAccessInterface dataAccess = new InMemoryTrashDataAccess();
        dataAccess.saveTask(new Task(1, GROUP_ID, "Buy snacks", "Chips and drinks"));
        dataAccess.saveTask(new Task(2, GROUP_ID, "Book study room", "Room 3"));
        dataAccess.saveTask(new Task(3, GROUP_ID, "Send slides", "To the group chat"));

        TrashViewModel viewModel = new TrashViewModel();
        TrashController controller = new TrashController(
                new TrashInteractor(dataAccess, new TrashPresenter(viewModel)));

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Trash");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new TrashView(controller, viewModel, GROUP_ID));
            frame.setSize(600, 350);
            frame.setVisible(true);
            controller.showTrash(GROUP_ID);
        });
    }
}