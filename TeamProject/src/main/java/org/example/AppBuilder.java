package org.example;

import data_access.*;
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
import interface_adapters.poll.presenters.PollViewModel;
import interface_adapters.poll.presenters.CreatePollPresenter;
import interface_adapters.poll.presenters.VoteOnPollPresenter;
import interface_adapters.poll.presenters.ClosePollPresenter;
import interface_adapters.poll.presenters.CreatePollController;
import interface_adapters.poll.presenters.VoteOnPollController;
import interface_adapters.poll.presenters.ClosePollController;
import interface_adapters.trash.TrashController;
import interface_adapters.trash.TrashPresenter;

import use_case.logout.LogoutInteractor;
import use_case.login.LoginInteractor;
import use_case.manage_attachments.add_attachment.FileStorageGateway;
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
import use_case.manage_attachments.add_attachment.AddAttachmentInteractor;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInteractor;

import entity.User;
import entity.UserFactory;
import entity.Group;

import view.*;
import view.trash.TrashView;
import view.AttachmentsPanel;
import data_access.CloudinaryFileStorage;
import data_access.HttpFileDownloader;
import interface_adapters.manage_attachments.AddAttachmentPresenter;
import interface_adapters.manage_attachments.AttachmentController;
import interface_adapters.manage_attachments.AttachmentState;
import interface_adapters.manage_attachments.AttachmentViewModel;
import interface_adapters.manage_attachments.ExportGroupFilesPresenter;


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
    private final ViewManagerModel viewManagerModel= new ViewManagerModel();
    private final LoginViewModel loginViewModel= new LoginViewModel();
    private final SignupViewModel signupViewModel = new SignupViewModel();
    private final LoggedInViewModel loggedInViewModel= new LoggedInViewModel();
    private final DashboardViewModel dashboardViewModel= new DashboardViewModel();
    private final GroupViewModel groupViewModel = new GroupViewModel();
    private final TaskTableViewModel taskTableViewModel = new TaskTableViewModel();
    private final CreateTaskViewModel createTaskViewModel = new CreateTaskViewModel();
    private final EditTaskViewModel editTaskViewModel = new EditTaskViewModel();
    private final PollViewModel pollViewModel = new PollViewModel();
    private final TrashViewModel trashViewModel = new TrashViewModel();
    private final AttachmentViewModel attachmentViewModel =
            new AttachmentViewModel();
    private final AttachmentsPanel attachmentsPanel = new AttachmentsPanel(attachmentViewModel);


    private final JFrame frame = new JFrame("Collaborative To-Do List");
    private final JPanel views = new Gradient(new CardLayout());
    private final CardLayout cardLayout = (CardLayout) views.getLayout();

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
    private String taskTableBackTarget = DashboardViewModel.VIEW_NAME;

    private final FileUserDataAccessObject userDataAccessObject =
            new FileUserDataAccessObject("users.csv", userFactory);
    private final FileGroupDataAccessObject groupDataAccessObject =
            new FileGroupDataAccessObject("groups.csv", userDataAccessObject);
    private final FileTaskDataAccessObject taskDataAccessObject =
            new FileTaskDataAccessObject("tasks.csv", userDataAccessObject);
    private final FilePollsDataAccessObject pollDataAccessObject =
            new FilePollsDataAccessObject(
                    "polls.csv",
                    "polls_options.csv",
                    "poll_votes.csv",
                    userDataAccessObject,
                    taskDataAccessObject
            );


    private final FileAttachmentDataAccessObject attachmentDataAccessObject =
            new FileAttachmentDataAccessObject("attachments.csv");
    private final FileStorageGateway fileStorage = createFileStorage();
    private static FileStorageGateway createFileStorage() {
        try {
            return new CloudinaryFileStorage();
        } catch (IllegalStateException ex) {
            System.err.println("Attachments disabled: " + ex.getMessage());
            return new UnavailableFileStorage(ex.getMessage());
        }
    }

    private final AttachmentTaskLookupAdapter attachmentTaskLookupAdapter =
            new AttachmentTaskLookupAdapter(taskDataAccessObject);

    private final HttpFileDownloader httpFileDownloader =
            new HttpFileDownloader();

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

    private final AddMemberPresenter addMemberPresenter = new AddMemberPresenter(groupViewModel, dashboardViewModel);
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

    private final AddAttachmentPresenter addAttachmentPresenter =
            new AddAttachmentPresenter(attachmentViewModel);
    private final AddAttachmentInteractor addAttachmentInteractor =
            new AddAttachmentInteractor(
                    attachmentTaskLookupAdapter,
                    groupDataAccessObject,
                    attachmentDataAccessObject,
                    fileStorage,
                    addAttachmentPresenter
            );


    private final ExportGroupFilesPresenter exportGroupFilesPresenter =
            new ExportGroupFilesPresenter(attachmentViewModel);
    private final ExportGroupFilesInteractor exportGroupFilesInteractor =
            new ExportGroupFilesInteractor(
                    groupDataAccessObject,
                    attachmentDataAccessObject,
                    httpFileDownloader,
                    exportGroupFilesPresenter
            );

    private final AttachmentController attachmentController =
            new AttachmentController(
                    addAttachmentInteractor,
                    exportGroupFilesInteractor
            );


    public AppBuilder(){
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
        dashboardView.setOnOpenGroup(groupId -> {
            taskTableBackTarget = DashboardViewModel.VIEW_NAME;
            trashController.showTrash(groupId);
        });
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
        taskTableView.setOnBack(() -> groupNavigator.navigateTo(taskTableBackTarget));
        attachmentsPanel.setController(attachmentController);


        taskTableView.setOnOpenPolls(task -> {
            String username = loggedInViewModel.getState().getUsername();
            User currentUser = userDataAccessObject.getByUsername(username);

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

            JFrame pollFrame = new JFrame("Availability Polls - " + task.getTask_name());
            pollFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            pollFrame.setSize(500, 400);
            pollFrame.setLocationRelativeTo(frame);
            pollFrame.add(pollDashboardView);
            pollFrame.setVisible(true);
        });

        taskTableView.setOnOpenAttachments(task -> {

            String username =
                    loggedInViewModel.getState().getUsername();

            AttachmentState state = attachmentViewModel.getState();

            state.setUsername(username);
            state.setTaskId(task.getTask_id());
            state.setGroupId(task.getGroupId());

            state.getRows().clear();

            for (entity.Attachment attachment : attachmentDataAccessObject.getByTask(task.getGroupId(), task.getTask_id())) {

                state.getRows().add(
                        new AttachmentState.Row(
                                attachment.getFileName(),
                                attachment.getUrl()
                        )
                );
            }

            state.setMessage("", false);
            attachmentViewModel.fireStateChanged();
            attachmentsPanel.setPreferredSize(new java.awt.Dimension(500, 380));
            javax.swing.JOptionPane.showMessageDialog(
                    frame,
                    attachmentsPanel,
                    "Task Attachments",
                    javax.swing.JOptionPane.PLAIN_MESSAGE
            );
        });

        taskTableView.setOnOpenTrash(groupId -> {TrashView trashView = new TrashView(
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

        manageGroupsView.setOnSeeMembers(groupId -> {
            Group group = groupDataAccessObject.get(groupId);

            if (group == null) {
                return;
            }

            javax.swing.JPanel membersPanel = new javax.swing.JPanel();
            membersPanel.setLayout(new javax.swing.BoxLayout(
                    membersPanel, javax.swing.BoxLayout.Y_AXIS
            ));

            for (String member : group.getMembers()) {
                User user = userDataAccessObject.getByUsername(member);

                if (user != null) {
                    javax.swing.JPanel memberPanel = new javax.swing.JPanel(
                            new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 2)
                    );

                    javax.swing.JLabel colorCircle = new javax.swing.JLabel("   ");
                    colorCircle.setOpaque(true);
                    colorCircle.setBackground(
                            java.awt.Color.decode(user.getColor())
                    );

                    javax.swing.JLabel nameLabel =
                            new javax.swing.JLabel(user.getName());

                    memberPanel.add(colorCircle);
                    memberPanel.add(nameLabel);

                    memberPanel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                    membersPanel.add(memberPanel);
                    memberPanel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));
                }
            }

            javax.swing.JDialog dialog = new javax.swing.JDialog(
                    frame, "Group Members", false
            );

            dialog.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
            dialog.add(membersPanel);
            dialog.setSize(300, 250);
            dialog.setLocationRelativeTo(frame);
            dialog.setVisible(true);
        });

        manageGroupsView.setOnOpenTasks(groupId -> {
            taskTableBackTarget = manageGroupsView.getViewName();
            switchGroupsController.execute(groupId);
            trashController.showTrash(groupId);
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