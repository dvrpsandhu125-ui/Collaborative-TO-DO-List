# Collaborative To-Do List
## Team Information
### Team Members
- Aretha Joshanna Octavienne
- Egshiglen Altankhuyag
- Mayumi Chua
- Veronica Kwon 
- Divroop Kaur Sandhu
---
## Project Description
### Problem
Plans, especially in group environments, often get lost because they're communicated as texts or spoken in conversation. People still have the motivation to do the plan, yet have no formal way to keep track of it because of the way it is communicated.

### Solution
A collaborative To-Do list where users can add, modify, and update tasks that groups would like done together. 

---
## User Stories
1. As a new user, I want to create a new account so that I can access the application. 
2. As a returning user, I want to log in to my account so that I can access my groups and events. 
3. As a user, I want to customize my username and profile picture, so that other users can recognise me.

4. As a group member, I want to manage the groups that I belong to, such as editing group information or leaving a group, so that I can keep my groups organized and relevant to me.

5. As a group member, I want to create a task with a name, description(it has character limit), and optional features such as a deadline, location, assigned roles, task status, and file attachment, so that my group members can view the task details, track deadlines, access relevant resources, and understand who is responsible for the task.

6. As a group member, I want to edit the task such as name, description, and optional features such as a deadline, location, assigned roles, and task status, and file attachment, so that I can keep the task information up to date and ensure that all group members can see the changes.

7. As a group member, I want to delete an existing task, so that the rest of my group can see it is removed from the group list.

8. As a group member, I want to recover a task from trash, so that the rest of my group can see it is back in the group.

9. As a group member, I want to have a poll for deadline, so that we can decide which date is preferable for other group members.

10. As a user, I want to undo my most recent unsaved change so that I can recover from accidental edits without re-entering information.

---
## Use Cases
### Creating Profile and Logging 

Primary actor: User

Preconditions: The user has access to the application.

Trigger: The user requests to create an account/sign in, log into account.

Success outcome: The user has an account, and can edit the information of the account.

Main success scenario:
	
		1.The user requests to create an account/ sign in.
		2.The system prompts the user to provide the name, password and color of the profile.
		3.The system checks that the username is not already taken/ The system checks if the request is   currently allowed.
		4.The system creates and saves the user's account.
		5.The system switches to a log-in screen.
		6.The user puts the name and password, and requests to log-in.
		7.The system checks if the request is currently allowed/ checks if username and password matches.
		8.The system successfully logs in to the account.

Extensions:

		3a. Username already exists
			The system informs the user and asks them to choose another username.
		3b. Invalid login credentials
			The system informs the user and requests their credentials again.
		7a. Username not found
			The system informs the username does not exist.
		10a. Cancel action
			The user can cancel an operation before saving, and the system discards unsaved changes.


### Creating, Editing a Group and Inviting Member

Primary Actor: Logged-in user

Preconditions: The user is logged in.

Trigger: The user request to create a group, invite a member, leave a group and edit information of the group

Success outcome: The user created, invited to a group and edited the name of the group.

Main success scenario:

		1.The user requests to create a group.
		2.The system prompts the user to provide the name of the group.
		3.The system creates and saves the group.
		4.The user requests to add another user by the username.
		5.The system prompts the user to provide the other user’s username.
		6.The system checks if that username exists.
		7.The system adds the user.
		8.The user prompts the leave the group.
		9.The system checks the request.
		10.The system removes the member.
		11.The user requests to edit the name of the group.
		12.The system prompts the user to change the name of the group.
		13.The system saves the updated information.
	
Extensions:

		6a. The other user’s username does not exist
			The system informs the user and asks them try again
		9a. The admin of the group cannot leave the group
			The system informs the admin
	





### Creating and Editing a Task

Primary Actor:  The user creating and editing a task

Precondition:

	The user is logged into the application.
	The user has created or joined a group.
	
Trigger: The user requests to create and edit a task

Success outcome: User added a new task and edited an existing task.

Main success scenario :

		1.The user requests to create a task.
		2.The system prompts the user to provide task information.
		3.The user provides the name and description of the task, and optionally adds a location, deadline date, attaches roles to group members, attaches file, and updates task status from ‘not started’, ‘in progress’, and ‘completed’.
		4.The system checks if the request is currently allowed.
		5.The system creates and saves the task.
		6.The user requests to edit an existing task
		7.The system prompts the user to provide current task information.
		8.The user modifies the name and description of the current task, adds, modifies, or removes the deadline, location, assigned roles, attaching file, and task status.
		9.The system checks if the request is currently allowed.
		10.The system saves the modified task.
			
Extensions:

		4a. Description length is exceeded character limit:
			 	The system explains it cannot exceed character limit, and asks them to try again.
		3a-8a. The group member skips any optional feature.
		3b. The user requests undo without saving any changes.
	

### Managing Dashboard and Editing Profile

Primary Actor: The user logging in, and switching between dashboard and group, and editing information of the account.

Preconditions:

	The user logged in
	The user may be in a group
	
Trigger: The user logging in and requesting to go to the dashboard and edit the profile information

Success Outcome: The user is on the dashboard.

Main Success Scenario:

		1.When the user is logging in, the system shows the dashboard.
		3.The user requests to go to the chosen group.
		4.The system checks the request and shows the group. 
		5.The user requests to edit the information of the account such as name, password, and color of the profile.
		6.The system prompts the user to change the information.
		7.The system checks if the request is currently allowed.
		8.The system successfully saves the updated profile.

Extensions:

		5a. The user requests to undo without saving any changes

### Deleting a Task and Recovering from Trash 

Primary Actor: The user deleting tasks, and recovering tasks from trash.

Preconditions:
	The user logged in
	The user may be in a group
	The user may have deleted a task before
	
Trigger: The user deleting task, and recovering task from trash

Success Outcome: The task is in trash, or recovered.

Main Success Scenario:

	The user accesses the trash management feature.
	The system displays the active and trashed tasks.
	The user requests to move an active task to the trash.
	The system moves the selected task to the trash and confirms the operation.
	The user requests to restore a trashed task.
	The system restores the selected task to its original collection and confirms the operation.

Extensions:

		2a. The user does not confirm
			The system does not delete the task
		3a. No task is selected
			The system asks a user to select a task first
		6a. The user does not confirm
			The system does not recover the task
			

### Manage Availability Poll

Primary actor: Group member

Preconditions: 
	The user is logged in
	The task exists and belongs to a group the user is a member of.
	
Trigger: The user wants to coordinate a suitable date and time with other group members.

Success outcome: Group members can vote on proposed dates and times, view the results, and reach a decision.

Main success scenario:

	1. The user opens a task.
	2. The user selects the option to create an availability poll.
	3. The system allows the user to enter multiple date and time options.
	4. The user publishes the poll.
	5. The system displays the poll to all members of the group.
	6. Group members select the options they are available for.
	7. The system records their votes.
	8. Members can view the updated voting results.
	9. The poll creator closes the poll and confirms the selected date and time.
	10. The system updates the task with the confirmed date and time.
	
Extensions: 

	3a. Invalid date or time is entered.
		The system informs the user that the date or time is invalid and asks them to correct it.

	4a. The user requests to do undo without saving any changes.
	
	6a. The group member has already voted.
		The system displays their existing vote and allows them to change their selection.

	7a. The system cannot save the member's vote.
		The system informs the member that their vote could not be saved and allows them to try again.

	9a. No poll option is selected when closing the poll.
		The system prompts the poll creator to select an option before confirming the poll.


---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Aretha | Creating Profile and Logging  |
| Divroop | Creating, Editing a Group and Inviting Member |
| Veronica | Managing Dashboard and Editing Profile |
| Egshiglen | Creating and Editing a Task |
| Mayumi | Deleting a Task and Recovering from Trash |


---
## Entities
### User -  a person with an account (username, password and profile colour)
### Group - a set of users who share tasks (an id, a name and its members)
### Task - an event that a group wants done: name, description, status (Not Started, In Progress, Completed), deadline, location and assigned members. A task can be moved to the trash and restored
### AvailabilityPoll - date and time options that group members vote on for a task
### Attachments - a file attached to a task: the file name and its Cloudinary link

---
## API Usage
**API Name:**
Cloudinary.com

**Documentation:** [Link](https://cloudinary.com/)

**How it is used in the program:**
When users make tasks in a group, each task has a “Files” button. This opens the attachments window of the user where group members can attach files to a task open them, and download all of the added files as a ZIP. With this, files are uploaded  for Cloudinary where the app stores each file’s name and link.  The Cloudinary key is not in the code as each person sets CLOUDINARY_URL (see setup details) on their own computer. 

**Some implementation specifics are:** 

+ entity.Attachment holds the file name, link, Cloudinary id, size, task, group and uploader.
+ Use cases add_attachment and export_group_files check group membership, file size and type, duplicates and the per-task limit before anything is uploaded.
+ The use cases depend on an interface, FileStorageGateway. data_access.CloudinaryFileStorage implements it with the Cloudinary Java SDK (it uploads the file and returns its secure link and id).
+ Attachment details are saved in attachments.csv; the files themselves stay in Cloudinary.
+ The ZIP is built in the app: it downloads each file through its link and zips them (HttpFileDownloader).
+ The Swing window (AttachmentsPanel) runs uploads off the UI thread so the app does not freeze.

---
## Design Diagrams

### UML Class Diagram


---
## How to Run
1. Install a Java IDE, preferably IntelliJ IDEA (free for students): https://www.jetbrains.com/shop/eform/students
2. Install Java (JDK) 25 or newer: https://www.oracle.com/java/technologies/downloads/
	* You can also download it inside IntelliJ: File > Project Structure > SDK > Download JDK
3. Make sure the following are available:
	* Maven: https://maven.apache.org/download.cgi (IntelliJ already includes Maven. Note: sometimes you may need to right-click the `pom.xml` file and select `Maven -> Reload project`)
	* javax.swing: https://docs.oracle.com/javase/tutorial/uiswing/index.html (comes with the JDK, nothing extra to download)
4. Install Git at https://git-scm.com/downloads
5. Fork and clone this repository
6. Open and click "Run 'App.main()'"

---
### Default Test Accounts
For convenient testing, demonstrations, and debugging, the application provides four default user accounts: `Alice`, `Bob`, `Charlie`, and `David`. Each account is initially created with the password `demo123`. These accounts allow testers to explore collaborative features without creating multiple accounts manually. They are intended for demonstration and testing only.

---
## Notes
Group 17 would like to thank Professor Jonathan Calver and our Lab TAs for their guidance and support through the project!

