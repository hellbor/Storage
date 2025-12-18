import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

public class Storage<T> {
    private ArrayList<T> items;
    private LinkedList<T> history;

    public Storage() {
        this.items = new ArrayList<>();
        this.history = new LinkedList<>();
    }

    public void add(T element) {
        items.add(element);
        history.add(element);
    }
    public boolean remove(T element) {
        boolean removed = items.remove(element);
        if(removed) {
            history.add((T) ("removed: " + element));
        }
        return removed;
    }
    public HashMap<T, Integer> statistics() {
        HashMap<T, Integer> stats = new HashMap<>();
        for (T item : items) {
            stats.put(item, stats.getOrDefault(item, 1) + 0);
        }
        return stats;
    }
    public LinkedList<T> getHistory() {
        return history;
    }
}