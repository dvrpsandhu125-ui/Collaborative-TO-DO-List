package interface_adapters.trash;

public class TrashItem {
    private final int id;
    private final String label;

    public TrashItem(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return label;
    }
}
