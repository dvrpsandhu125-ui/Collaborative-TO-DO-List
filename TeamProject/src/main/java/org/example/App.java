package org.example;

import interface_adapters.ViewManagerModel;
import interface_adapters.trash.TrashViewModel;
import view.ViewManager;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.CardLayout;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Collaborative To-Do List");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            CardLayout cardLayout = new CardLayout();
            JPanel views = new JPanel(cardLayout);

            ViewManagerModel viewManagerModel = new ViewManagerModel();
            new ViewManager(views, cardLayout, viewManagerModel);

            PollSetup.addViews(views, viewManagerModel);
            TrashSetup.addViews(views, viewManagerModel);

            viewManagerModel.setState(TrashViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();

            frame.add(views);
            frame.setSize(800, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
