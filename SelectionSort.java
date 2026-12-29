import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {
  public static void selectionSort(ArrayList<Student> students, Comparator<Student> comparator) {
    for (int i = 0; i < students.size() - 1; ++i) {
      int smallestIndex = i;

      for (int j = i + 1; j < students.size(); ++j) {
        if (comparator.compare(students.get(j), students.get(smallestIndex)) < 0) {
          smallestIndex = j;
        }
      }

      Student temp = students.get(i);
      students.set(i, students.get(smallestIndex));
      students.set(smallestIndex, temp);
    }
  }
}