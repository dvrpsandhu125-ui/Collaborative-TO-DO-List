package interface_adapters.create_edit_group;

import java.util.LinkedHashMap;
import java.util.Map;

public class GroupMemento {

    private final Map<String, String> draftGroupNames;

    public GroupMemento(GroupState state) {
        this.draftGroupNames =
                new LinkedHashMap<>(state.getDraftGroupNames());
    }

    public Map<String, String> getDraftGroupNames() {
        return new LinkedHashMap<>(draftGroupNames);
    }
}
