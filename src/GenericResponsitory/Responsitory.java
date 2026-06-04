package GenericResponsitory;
import java.util.ArrayList;
public class Responsitory <T>{
    ArrayList<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void displayAll() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    public int count() {
        return items.size();
    }
}
