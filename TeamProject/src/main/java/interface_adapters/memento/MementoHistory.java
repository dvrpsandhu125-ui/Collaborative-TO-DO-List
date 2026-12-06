package interface_adapters.memento;

import java.util.Stack;

public class MementoHistory<T> {

    private final Stack<T> history = new Stack<>();

    public void save(T memento) {
        history.push(memento);
    }

    public T undo() {
        if (!history.isEmpty()) {
            return history.pop();
        }else{
            return null;
        }
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    public void clear() {
        history.clear();
    }
}
