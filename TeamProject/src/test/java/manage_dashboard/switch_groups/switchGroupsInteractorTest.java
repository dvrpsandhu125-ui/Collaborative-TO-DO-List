package manage_dashboard;

import entity.Group;
import entity.GroupFactory;
import data_access.InMemoryGroupDataAccessObject;
import org.junit.jupiter.api.Test;
import use_case.manage_dashboard.switch_groups.*;

import static org.junit.jupiter.api.Assertions.*;

//success test - means that output data will return the group that is currently read
// no saving is required !
//fail test - no others...

class switchGroupsInteractorTest {
    @Test
    void successTest() {
        GroupFactory groupFactory = new GroupFactory();
        Group group = groupFactory.create("TestGroup", 123);

        InMemoryGroupDataAccessObject switchRepository = new InMemoryGroupDataAccessObject();
        switchRepository.save(group);

        SwitchGroupsInputData inputData = new SwitchGroupsInputData(123);

        Group groupSelected = switchRepository.getGroup(123);

        SwitchGroupsOutputBoundary successPresenter = new SwitchGroupsOutputBoundary() {

            @Override
            public void prepareSuccessView(SwitchGroupsOutputData outputData) {
                assertEquals(123, outputData.getGroupId());
                assertEquals("TestGroup", outputData.getGroupName());
                assertEquals(123, groupSelected.getGroupId());
                assertEquals("TestGroup", groupSelected.getGroupName());

            }

        };

        SwitchGroupsInputBoundary interactor = new SwitchGroupsInteractor(switchRepository, successPresenter);
        interactor.execute(inputData);
    }
}
