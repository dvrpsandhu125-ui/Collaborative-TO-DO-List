package creating_editing_task.creating_task;

import data_access.InMemoryTaskDataAccessObject;
import entity.Task;
import org.junit.jupiter.api.Test;
import use_case.create_editing_task.creating_task.*;
import use_case.create_editing_task.editing_task.EditTaskInputData;
import use_case.create_editing_task.editing_task.EditTaskInteractor;
import use_case.create_editing_task.editing_task.EditTaskOutputBoundary;
import use_case.create_editing_task.editing_task.EditTaskOutputData;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class EditingTaskInteractorTest {

    InMemoryTaskDataAccessObject taskRepository =
            new InMemoryTaskDataAccessObject();

    Task originalTask = new Task(
            "1",
            1,
            "Cleaning",
            "Clean bathroom",
            "Not Started",
            null,
            "Home",
            new ArrayList<>()
    );


    @Test
    void succesTest(){
        taskRepository.saveTask(originalTask);

        EditTaskInputData inputData = new EditTaskInputData(
                "1",
                1,
                "Shopping",
                "Buy groceries",
                "In Progress",
                LocalDate.of(2026, 12, 5),
                "Supermarket",
                new ArrayList<>()
        );

        EditTaskOutputBoundary successPresenter = new EditTaskOutputBoundary(){

                @Override
                public void prepareSuccessView(EditTaskOutputData response){

                     Task task= taskRepository.getTask(1);

                     assertNotNull(task);
                    assertEquals(1, task.getTask_id());
                    assertEquals("1", task.getGroupId());
                     assertEquals("Shopping", task.getTask_name());
                     assertEquals("Buy groceries", task.getTask_description());
                     assertEquals(LocalDate.of(2026, 12, 5), task.getDeadline());
                     assertEquals("In Progress", task.getTask_status());
                     assertEquals("Supermarket", task.getLocation());
                    assertTrue(task.getAssignedMembers().isEmpty());
                 }

                @Override
                public void prepareFailView(String response) {
                    fail("Use case fail is unexpected");
                }
        };
        EditTaskInteractor editTaskInteractor = new EditTaskInteractor(taskRepository, successPresenter);
        editTaskInteractor.execute(inputData);
    }

    @Test
    void failureDescriptionLimitTest(){
        taskRepository.saveTask(originalTask);

        EditTaskInputData inputData = new EditTaskInputData(
                "1",
                1,
                "Shopping",
                "a".repeat(201),
                "In Progress",
                LocalDate.of(2026, 12, 5),
                "Supermarket",
                new ArrayList<>()
        );

        EditTaskOutputBoundary failurePresenter = new EditTaskOutputBoundary() {
            @Override
            public void prepareSuccessView(EditTaskOutputData response) {
                fail("Use case success is unexpected");
            }

            @Override
            public void prepareFailView(String response) {
                assertEquals("The description cannot exceed 200 characters.", response);
                Task task = taskRepository.getTask(1);

                assertNotNull(task);
                assertEquals("Cleaning", task.getTask_name());
                assertEquals("Clean bathroom", task.getTask_description());
                assertEquals("Not Started", task.getTask_status());
                assertNull(task.getDeadline());
                assertEquals("Home", task.getLocation());
                assertTrue(task.getAssignedMembers().isEmpty());
            }
    };
        EditTaskInteractor editTaskInteractor = new EditTaskInteractor(taskRepository, failurePresenter);
        editTaskInteractor.execute(inputData);
}
    @Test
    void failureEmptyNameTest() {
        taskRepository.saveTask(originalTask);

        EditTaskInputData inputData = new EditTaskInputData(
                "1",
                1,
                "",
                "Buy groceries",
                "In Progress",
                LocalDate.of(2026, 12, 5),
                "Supermarket",
                new ArrayList<>()
        );

        EditTaskOutputBoundary failurePresenter = new EditTaskOutputBoundary() {
            @Override
            public void prepareSuccessView(EditTaskOutputData response) {
                fail("Use case success is unexpected");
            }

            @Override
            public void prepareFailView(String response) {
                assertEquals("Task name cannot be empty.", response);

                Task task = taskRepository.getTask(1);

                assertNotNull(task);
                assertEquals("Cleaning", task.getTask_name());
                assertEquals("Clean bathroom", task.getTask_description());
                assertEquals("Not Started", task.getTask_status());
                assertNull(task.getDeadline());
                assertEquals("Home", task.getLocation());
                assertTrue(task.getAssignedMembers().isEmpty());
            }
        };

        EditTaskInteractor editTaskInteractor =
                new EditTaskInteractor(taskRepository, failurePresenter);

        editTaskInteractor.execute(inputData);
    }

    @Test
    void failureEmptyDescriptionTest() {
        taskRepository.saveTask(originalTask);

        EditTaskInputData inputData = new EditTaskInputData(
                "1",
                1,
                "Shopping",
                "",
                "In Progress",
                LocalDate.of(2026, 12, 5),
                "Supermarket",
                new ArrayList<>()
        );

        EditTaskOutputBoundary failurePresenter = new EditTaskOutputBoundary() {
            @Override
            public void prepareSuccessView(EditTaskOutputData response) {
                fail("Use case success is unexpected");
            }

            @Override
            public void prepareFailView(String response) {
                assertEquals("Task description cannot be empty.", response);

                Task task = taskRepository.getTask(1);

                assertNotNull(task);
                assertEquals("Cleaning", task.getTask_name());
                assertEquals("Clean bathroom", task.getTask_description());
                assertEquals("Not Started", task.getTask_status());
                assertNull(task.getDeadline());
                assertEquals("Home", task.getLocation());
                assertTrue(task.getAssignedMembers().isEmpty());
            }
        };

        EditTaskInteractor editTaskInteractor =
                new EditTaskInteractor(taskRepository, failurePresenter);

        editTaskInteractor.execute(inputData);
    }
}
