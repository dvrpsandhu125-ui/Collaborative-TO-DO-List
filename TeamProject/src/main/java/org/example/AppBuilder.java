package org.example;

import interface_adapters.ViewManagerModel;
import interface_adapters.login.LoginViewModel;
import interface_adapters.signup.SignupViewModel;
import interface_adapters.logged_in.LoggedInViewModel;
import interface_adapters.manage_dashboard.DashboardViewModel;
import interface_adapters.login.LoginPresenter;
import interface_adapters.login.LoginController;
import interface_adapters.signup.SignupPresenter;
import interface_adapters.signup.SignupController;
import interface_adapters.logout.LogoutController;
import interface_adapters.logout.LogoutPresenter;
import interface_adapters.logged_in.ChangePasswordController;
import interface_adapters.logged_in.ChangePasswordPresenter;
import interface_adapters.manage_dashboard.EditProfileViewModel;
import interface_adapters.manage_dashboard.EditNameController;
import interface_adapters.manage_dashboard.EditNamePresenter;
import interface_adapters.manage_dashboard.EditPasswordController;
import interface_adapters.manage_dashboard.EditPasswordPresenter;
import interface_adapters.manage_dashboard.EditColorController;
import interface_adapters.manage_dashboard.EditColorPresenter;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.Navigator;
import interface_adapters.create_edit_group.CreateGroupPresenter;
import interface_adapters.create_edit_group.AddMemberPresenter;
import interface_adapters.create_edit_group.EditGroupNamePresenter;
import interface_adapters.creating_editing_task.CreateTaskPresenter;
import interface_adapters.creating_editing_task.EditTaskPresenter;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.creating_editing_task.CreateTaskViewModel;
import interface_adapters.creating_editing_task.EditTaskViewModel;
import interface_adapters.creating_editing_task.CreateTaskController;
import interface_adapters.creating_editing_task.EditTaskController;
import interface_adapters.switch_groups.SwitchGroupsPresenter;
import interface_adapters.switch_groups.SwitchGroupsController;
import interface_adapters.trash.TrashViewModel;
import interface_adapters.view_models.PollViewModel;
import interface_adapters.presenters.CreatePollPresenter;
import interface_adapters.presenters.VoteOnPollPresenter;
import interface_adapters.presenters.ClosePollPresenter;
import interface_adapters.controllers.CreatePollController;
import interface_adapters.controllers.VoteOnPollController;
import interface_adapters.controllers.ClosePollController;
import interface_adapters.trash.TrashController;
import interface_adapters.trash.TrashPresenter;

import use_case.logout.LogoutInteractor;
import use_case.login.LoginInteractor;
import use_case.signup.SignupInteractor;
import use_case.change_password.ChangePasswordInteractor;
import use_case.manage_dashboard.edit_name.EditNameInteractor;
import use_case.manage_dashboard.edit_password.EditPasswordInteractor;
import use_case.manage_dashboard.edit_color.EditColorInteractor;
import use_case.create_edit_group.create_group.CreateGroupInteractor;
import use_case.create_edit_group.add_member.AddMemberInteractor;
import use_case.create_edit_group.edit_group_name.EditGroupNameInteractor;
import use_case.create_editing_task.creating_task.CreateTaskInteractor;
import use_case.create_editing_task.editing_task.EditTaskInteractor;
import use_case.manage_dashboard.switch_groups.SwitchGroupsInteractor;
import use_case.create_poll.CreatePollInteractor;
import use_case.vote_on_poll.VoteOnPollInteractor;
import use_case.close_poll.ClosePollInteractor;
import use_case.trash.TrashInteractor;

import entity.User;
import entity.UserFactory;
import data_access.FileUserDataAccessObject;
import use_case.create_edit_group.GroupDataAccessInterface;
import data_access.InMemoryGroupDataAccessObject;
import data_access.InMemoryTaskDataAccessObject;
import data_access.InMemoryPollDataAccessObject;

import view.ViewManager;
import view.LoginView;
import view.SignupView;
import view.LoggedInView;
import view.DashboardView;
import view.EditProfileView;
import view.CreateGroupView;
import view.ManageGroupsView;
import view.TaskTableView;
import view.CreateTaskView;
import view.EditTaskView;
import view.PollDashboardView;
import view.trash.TrashView;
import view.AttachmentsPanel;
import data_access.CloudinaryFileStorage;
import data_access.HttpFileDownloader;
import data_access.InMemoryAttachmentDataAccessObject;
import entity.Attachment;
import interface_adapters.manage_attachments.AddAttachmentPresenter;
import interface_adapters.manage_attachments.AttachmentController;
import interface_adapters.manage_attachments.AttachmentState;
import interface_adapters.manage_attachments.AttachmentViewModel;
import interface_adapters.manage_attachments.ExportGroupFilesPresenter;
import use_case.manage_attachments.add_attachment.AddAttachmentInteractor;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInteractor;


import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;

/**
 * Constructs and connects the application's views, controllers,
 * use cases, presenters, and data access objects.
 * <p>
 * Also configures the availability poll feature, including
 * creating polls, voting, and closing polls.
 */
public class AppBuilder {
  private final ViewManagerModel viewManagerModel = new ViewManagerModel();
  private final LoginViewModel loginViewModel = new LoginViewModel();
  private final SignupViewModel signupViewModel = new SignupViewModel();
  private final LoggedInViewModel loggedInViewModel = new LoggedInViewModel();
  private final DashboardViewModel dashboardViewModel = new DashboardViewModel();
  private final GroupViewModel groupViewModel = new GroupViewModel();
  private final TaskTableViewModel taskTableViewModel = new TaskTableViewModel();
  private final CreateTaskViewModel createTaskViewModel = new CreateTaskViewModel();
  private final EditTaskViewModel editTaskViewModel = new EditTaskViewModel();
  private final PollViewModel pollViewModel = new PollViewModel();
  private final TrashViewModel trashViewModel = new TrashViewModel();

<<<<<<< HEAD
    private final JFrame frame = new JFrame("Collaborative To-Do List");
    private final JPanel views = new view.Gradient(new CardLayout());
    private final CardLayout cardLayout = (CardLayout) views.getLayout();
=======
  private final JFrame frame = new JFrame("Collaborative To-Do List");
  private final JPanel views = new JPanel(new CardLayout());
  private final CardLayout cardLayout = (CardLayout) views.getLayout();
>>>>>>> origin/main

  private final EditProfileViewModel editProfileViewModel = new EditProfileViewModel();

  private final ViewManager viewManager = new ViewManager(views, cardLayout, viewManagerModel);
  private final LoginView loginView = new LoginView(loginViewModel);
  private final SignupView signupView = new SignupView(signupViewModel);
  private final LoggedInView loggedInView = new LoggedInView(loggedInViewModel);
  private final DashboardView dashboardView = new DashboardView(dashboardViewModel);
  private final EditProfileView editProfileView = new EditProfileView(editProfileViewModel);
  private final CreateGroupView createGroupView = new CreateGroupView(groupViewModel);
  private final ManageGroupsView manageGroupsView = new ManageGroupsView(groupViewModel);
  private final Navigator groupNavigator = viewName -> {
    viewManagerModel.setState(viewName);
    viewManagerModel.notifyViewChanged();
  };
  private final TaskTableView taskTableView =
      new TaskTableView(taskTableViewModel, createTaskViewModel, editTaskViewModel);
  private final CreateTaskView createTaskView = new CreateTaskView(createTaskViewModel);
  private final EditTaskView editTaskView = new EditTaskView(editTaskViewModel);

  private final UserFactory userFactory = new UserFactory();

<<<<<<< HEAD
    private final FileUserDataAccessObject userDataAccessObject =
            new FileUserDataAccessObject("users.csv", userFactory);
    private final InMemoryGroupDataAccessObject groupDataAccessObject = new InMemoryGroupDataAccessObject();
    private final InMemoryTaskDataAccessObject taskDataAccessObject = new InMemoryTaskDataAccessObject();
    private final InMemoryAttachmentDataAccessObject attachmentDataAccessObject = new InMemoryAttachmentDataAccessObject();
    private final AttachmentViewModel attachmentViewModel = new AttachmentViewModel();
    private final AttachmentsPanel attachmentsPanel = new AttachmentsPanel(attachmentViewModel);
    private final InMemoryPollDataAccessObject pollDataAccessObject =
            new InMemoryPollDataAccessObject();
=======
  private final FileUserDataAccessObject userDataAccessObject =
      new FileUserDataAccessObject("users.csv", userFactory);
  private final InMemoryGroupDataAccessObject groupDataAccessObject = new InMemoryGroupDataAccessObject();
  private final InMemoryTaskDataAccessObject taskDataAccessObject = new InMemoryTaskDataAccessObject();
  private final InMemoryPollDataAccessObject pollDataAccessObject =
      new InMemoryPollDataAccessObject();
>>>>>>> origin/main

  private final LoginPresenter loginPresenter = new LoginPresenter(
      viewManagerModel,
      loggedInViewModel,
      loginViewModel,
      editProfileViewModel,
      userDataAccessObject,
      dashboardViewModel,
      groupDataAccessObject
  );
  private final LoginInteractor loginInteractor = new LoginInteractor(userDataAccessObject, loginPresenter);
  private final LoginController loginController = new LoginController(loginInteractor);

  private final SignupPresenter signupPresenter = new SignupPresenter(viewManagerModel, signupViewModel, loginViewModel);
  private final SignupInteractor signupInteractor =
      new SignupInteractor(userDataAccessObject, signupPresenter, userFactory);
  private final SignupController signupController = new SignupController(signupInteractor);

  private final LogoutPresenter logoutPresenter = new LogoutPresenter(viewManagerModel, loggedInViewModel, loginViewModel);
  private final LogoutInteractor logoutInteractor = new LogoutInteractor(userDataAccessObject, logoutPresenter);
  private final LogoutController logoutController = new LogoutController(logoutInteractor);

  private final ChangePasswordPresenter changePasswordPresenter = new ChangePasswordPresenter(loggedInViewModel);
  private final ChangePasswordInteractor changePasswordInteractor =
      new ChangePasswordInteractor(userDataAccessObject, changePasswordPresenter, userFactory);
  private final ChangePasswordController changePasswordController = new ChangePasswordController(changePasswordInteractor);

  private final EditNamePresenter editNamePresenter = new EditNamePresenter(editProfileViewModel, dashboardViewModel);
  private final EditNameInteractor editNameInteractor =
      new EditNameInteractor(userDataAccessObject, editNamePresenter, userFactory);
  private final EditNameController editNameController = new EditNameController(editNameInteractor);

  private final EditPasswordPresenter editPasswordPresenter = new EditPasswordPresenter(editProfileViewModel);
  private final EditPasswordInteractor editPasswordInteractor =
      new EditPasswordInteractor(userDataAccessObject, editPasswordPresenter, userFactory);
  private final EditPasswordController editPasswordController = new EditPasswordController(editPasswordInteractor);

  private final EditColorPresenter editColorPresenter = new EditColorPresenter(editProfileViewModel, dashboardViewModel);
  private final EditColorInteractor editColorInteractor =
      new EditColorInteractor(userDataAccessObject, editColorPresenter, userFactory);
  private final EditColorController editColorController = new EditColorController(editColorInteractor);

  private final CreateGroupPresenter createGroupPresenter =
      new CreateGroupPresenter(groupViewModel, dashboardViewModel, groupNavigator);
  private final CreateGroupInteractor createGroupInteractor =
      new CreateGroupInteractor(groupDataAccessObject, createGroupPresenter);

  private final AddMemberPresenter addMemberPresenter = new AddMemberPresenter(groupViewModel);
  private final AddMemberInteractor addMemberInteractor =
      new AddMemberInteractor(groupDataAccessObject, userDataAccessObject, addMemberPresenter);

  private final EditGroupNamePresenter editGroupNamePresenter =
      new EditGroupNamePresenter(groupViewModel, dashboardViewModel);
  private final EditGroupNameInteractor editGroupNameInteractor =
      new EditGroupNameInteractor(groupDataAccessObject, editGroupNamePresenter);

  private final CreateTaskPresenter createTaskPresenter =
      new CreateTaskPresenter(taskTableViewModel, createTaskViewModel, null);
  private final CreateTaskInteractor createTaskInteractor =
      new CreateTaskInteractor(taskDataAccessObject, createTaskPresenter);
  private final CreateTaskController createTaskController =
      new CreateTaskController(createTaskInteractor);

  private final EditTaskPresenter editTaskPresenter =
      new EditTaskPresenter(taskTableViewModel, editTaskViewModel);
  private final EditTaskInteractor editTaskInteractor =
      new EditTaskInteractor(taskDataAccessObject, editTaskPresenter);
  private final EditTaskController editTaskController =
      new EditTaskController(editTaskInteractor);

  private final SwitchGroupsPresenter switchGroupsPresenter =
      new SwitchGroupsPresenter(dashboardViewModel, taskTableViewModel, viewManagerModel);
  private final SwitchGroupsInteractor switchGroupsInteractor =
      new SwitchGroupsInteractor(groupDataAccessObject, switchGroupsPresenter);
  private final SwitchGroupsController switchGroupsController =
      new SwitchGroupsController(switchGroupsInteractor);

  private final CreatePollPresenter createPollPresenter = new CreatePollPresenter(pollViewModel);
  private final CreatePollInteractor createPollInteractor =
      new CreatePollInteractor(pollDataAccessObject, createPollPresenter);
  private final CreatePollController createPollController = new CreatePollController(createPollInteractor);

  private final VoteOnPollPresenter voteOnPollPresenter = new VoteOnPollPresenter(pollViewModel);
  private final VoteOnPollInteractor voteOnPollInteractor =
      new VoteOnPollInteractor(pollDataAccessObject, voteOnPollPresenter);
  private final VoteOnPollController voteOnPollController = new VoteOnPollController(voteOnPollInteractor);

  private final ClosePollPresenter closePollPresenter = new ClosePollPresenter(pollViewModel);
  private final ClosePollInteractor closePollInteractor =
      new ClosePollInteractor(pollDataAccessObject, closePollPresenter);
  private final ClosePollController closePollController = new ClosePollController(closePollInteractor);

  private final TrashPresenter trashPresenter = new TrashPresenter(trashViewModel, taskTableViewModel);
  private final TrashInteractor trashInteractor = new TrashInteractor(taskDataAccessObject, trashPresenter);
  private final TrashController trashController = new TrashController(trashInteractor);

  private final GroupController groupController =
      new GroupController(createGroupInteractor, addMemberInteractor, editGroupNameInteractor);


  public AppBuilder() {
    views.add(loginView, LoginViewModel.VIEW_NAME);
    views.add(signupView, SignupViewModel.VIEW_NAME);
    views.add(loggedInView, LoggedInViewModel.VIEW_NAME);
    views.add(dashboardView, DashboardViewModel.VIEW_NAME);
    views.add(createGroupView, createGroupView.getViewName());
    views.add(manageGroupsView, manageGroupsView.getViewName());
    views.add(taskTableView, "task table");
    views.add(createTaskView, "create task");
    views.add(editTaskView, "edit task");

    loginView.setLoginController(loginController);
    loginView.setSignupNavigation(signupViewModel, viewManagerModel);
    signupView.setSignupController(signupController);
    loggedInView.setLogoutController(logoutController);
    loggedInView.setChangePasswordController(changePasswordController);
    dashboardView.setEditProfileView(editProfileView);
    dashboardView.setSwitchGroupsController(switchGroupsController);
    dashboardView.setOnLogout(() -> logoutController.execute());
    editProfileView.setEditNameController(editNameController);
    editProfileView.setEditPasswordController(editPasswordController);
    editProfileView.setEditColorController(editColorController);
    createGroupView.setController(groupController);
    manageGroupsView.setController(groupController);
    createTaskView.setCreateTaskController(createTaskController);
    editTaskView.setEditTaskController(editTaskController);
    createTaskView.setOnCancel(() -> groupNavigator.navigateTo("task table"));
    editTaskView.setOnCancel(() -> groupNavigator.navigateTo("task table"));
    createTaskPresenter.setOnSuccess(() -> groupNavigator.navigateTo("task table"));
    editTaskPresenter.setOnSuccess(() -> groupNavigator.navigateTo("task table"));
    taskTableView.setOnCreateTask(() -> groupNavigator.navigateTo("create task"));
    taskTableView.setOnEditTask(() -> groupNavigator.navigateTo("edit task"));
    taskTableView.setOnBack(() -> groupNavigator.navigateTo("manage groups"));

    taskTableView.setOnOpenPolls(task -> {
      String username = loggedInViewModel.getState().getUsername();
      String userId = userDataAccessObject.getCurrentUserId();
      User currentUser = userDataAccessObject.get(userId);

      if (currentUser == null) {
        javax.swing.JOptionPane.showMessageDialog(
            frame, "Could not find the logged-in user.");
        return;
      }


      PollDashboardView pollDashboardView = new PollDashboardView(
          pollDataAccessObject,
          createPollController,
          voteOnPollController,
          closePollController,
          task,
          currentUser,
          pollViewModel
      );

<<<<<<< HEAD
            JFrame pollFrame = new JFrame("Availability Polls - " + task.getTask_name());
            pollFrame.setContentPane(new view.Gradient(new java.awt.BorderLayout()));
            pollFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            pollFrame.setSize(500, 400);
            pollFrame.setLocationRelativeTo(frame);
            view.UIStyle.applyTo(pollDashboardView);
            pollFrame.add(pollDashboardView);
            pollFrame.setVisible(true);
        });

        taskTableView.setOnOpenAttachments(task -> {
            // Without the CLOUDINARY_URL setting, show a message instead of crashing
            CloudinaryFileStorage storage;
            try {
                storage = new CloudinaryFileStorage();
            } catch (IllegalStateException e) {
                javax.swing.JOptionPane.showMessageDialog(frame,
                        "Attachments need the CLOUDINARY_URL setting.");
                return;
            }

            AddAttachmentInteractor addAttachmentInteractor = new AddAttachmentInteractor(
                    taskDataAccessObject, groupDataAccessObject, attachmentDataAccessObject,
                    storage, new AddAttachmentPresenter(attachmentViewModel));
            ExportGroupFilesInteractor exportGroupFilesInteractor = new ExportGroupFilesInteractor(
                    groupDataAccessObject, attachmentDataAccessObject, new HttpFileDownloader(),
                    new ExportGroupFilesPresenter(attachmentViewModel));
            attachmentsPanel.setController(
                    new AttachmentController(addAttachmentInteractor, exportGroupFilesInteractor));

            AttachmentState state = attachmentViewModel.getState();
            state.setUsername(dashboardViewModel.getState().getUsername());
            state.setGroupId(task.getGroupId());
            state.setTaskId(task.getTask_id());
            state.getRows().clear();
            for (Attachment attachment : attachmentDataAccessObject.getByTaskId(task.getTask_id())) {
                state.getRows().add(new AttachmentState.Row(attachment.getFileName(), attachment.getUrl()));
            }
            state.setMessage(" ", false);
            attachmentViewModel.fireStateChanged();

            JFrame attachmentsFrame = new JFrame("Files - " + task.getTask_name());
            attachmentsFrame.setContentPane(new view.Gradient(new java.awt.BorderLayout()));
            attachmentsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            view.UIStyle.applyTo(attachmentsPanel);
            attachmentsFrame.add(attachmentsPanel);
            attachmentsFrame.setSize(450, 350);
            attachmentsFrame.setLocationRelativeTo(frame);
            attachmentsFrame.setVisible(true);
        });

        taskTableView.setOnOpenTrash(groupId -> {TrashView trashView = new TrashView(
                trashController,
                trashViewModel,
                groupId);

            JFrame trashFrame = new JFrame("Trash");
            trashFrame.setContentPane(new view.Gradient(new java.awt.BorderLayout()));
            trashFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            view.UIStyle.applyTo(trashView);
            trashFrame.add(trashView);
            trashFrame.setSize(700, 400);
            trashFrame.setLocationRelativeTo(null);
            trashFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    taskTableViewModel.notifyStateChanged();
                }
            });
            trashFrame.setVisible(true);
            trashController.showTrash(groupId);
        });
=======
      JFrame pollFrame = new JFrame("Availability Polls - " + task.getTask_name());
      pollFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      pollFrame.setSize(500, 400);
      pollFrame.setLocationRelativeTo(frame);
      pollFrame.add(pollDashboardView);
      pollFrame.setVisible(true);
    });

    taskTableView.setOnOpenTrash(groupId -> {
      TrashView trashView = new TrashView(
          trashController,
          trashViewModel,
          groupId);

      JFrame trashFrame = new JFrame("Trash");
      trashFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      trashFrame.add(trashView);
      trashFrame.setSize(700, 400);
      trashFrame.setLocationRelativeTo(null);
      trashFrame.addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosed(java.awt.event.WindowEvent e) {
          taskTableViewModel.notifyStateChanged();
        }
      });
      trashFrame.setVisible(true);
      trashController.showTrash(groupId);
    });
>>>>>>> origin/main

    createGroupView.setOnBack(() -> groupNavigator.navigateTo(DashboardViewModel.VIEW_NAME));
    manageGroupsView.setOnBack(() -> groupNavigator.navigateTo(DashboardViewModel.VIEW_NAME));
    manageGroupsView.setOnCreateGroup(() -> groupNavigator.navigateTo(createGroupView.getViewName()));
    dashboardView.setOnAddGroup(() -> {
      GroupState state = groupViewModel.getState();
      state.setUsername(dashboardViewModel.getState().getUsername());
      state.setGroupName("");
      state.setError("");
      groupViewModel.fireStateChanged();
      groupNavigator.navigateTo(createGroupView.getViewName());
    });

    dashboardView.setOnManageGroups(() -> {
      GroupState state = groupViewModel.getState();
      state.setUsername(dashboardViewModel.getState().getUsername());
      state.setError("");
      state.getGroups().clear();
      state.getGroups().putAll(dashboardViewModel.getState().getGroups());
      groupViewModel.fireStateChanged();
      groupNavigator.navigateTo(manageGroupsView.getViewName());
    });

    manageGroupsView.setOnInvite(groupId -> {
      String usernameToAdd = javax.swing.JOptionPane.showInputDialog(
          frame,
          "Enter the username of the person to invite:"
      );
      if (usernameToAdd != null && !usernameToAdd.trim().isEmpty()) {
        String requester = groupViewModel.getState().getUsername();
        groupController.addMember(requester, groupId, usernameToAdd.trim());
        if (groupViewModel.getState().getError().isEmpty()) {
          javax.swing.JOptionPane.showMessageDialog(frame, "Member added successfully!");
        }
      }
    });

    manageGroupsView.setOnOpenTasks(groupId -> {
      switchGroupsController.execute(groupId);
    });

    viewManagerModel.setState(LoginViewModel.VIEW_NAME);
    viewManagerModel.notifyViewChanged();
  }

  public void build() {
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setContentPane(views);
    frame.setSize(900, 600);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }
}
