package org.example;

import data_access.InMemoryTrashDataAccess;
import entity.Task;
import interface_adapters.ViewManagerModel;
import interface_adapters.trash.TrashController;
import interface_adapters.trash.TrashPresenter;
import interface_adapters.trash.TrashViewModel;
import use_case.trash.TrashDataAccessInterface;
import use_case.trash.TrashInteractor;
import view.trash.TrashView;

import javax.swing.JPanel;

public class TrashSetup {
    private static final String GROUP_ID = "group-1";

    public static void addViews(JPanel views, ViewManagerModel viewManagerModel) {
        TrashDataAccessInterface dataAccess = new InMemoryTrashDataAccess();
        dataAccess.saveTask(new Task(1, GROUP_ID, "Buy plates", "Need 3 bowls and 3 plates."));
        dataAccess.saveTask(new Task(2, GROUP_ID, "Make reso", "Maybe at Cactus Club?"));
        dataAccess.saveTask(new Task(3, GROUP_ID, "Send presents to friends", "Double check list"));

        TrashViewModel viewModel = new TrashViewModel();
        TrashController controller = new TrashController(
                new TrashInteractor(dataAccess, new TrashPresenter(viewModel)));

        TrashView trashView = new TrashView(controller, viewModel, GROUP_ID);
        views.add(trashView, TrashViewModel.VIEW_NAME);

        controller.showTrash(GROUP_ID);
    }
}