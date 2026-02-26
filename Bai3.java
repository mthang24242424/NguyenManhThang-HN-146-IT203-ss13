import java.util.ArrayList;
import java.util.List;

public class Bai3 {

    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {
        List<T> result = new ArrayList<>();

        for (T item : listA) {
            if (listB.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Test case 1: Integer
        List<Integer> noi = List.of(101, 102, 105);
        List<Integer> ngoai = List.of(102, 105, 108);

        List<Integer> commonInt = findCommonPatients(noi, ngoai);
        System.out.println("Test Case 1 Output: " + commonInt);

        // Test case 2: String
        List<String> bhytNoi = List.of("DN01", "DN02", "DN03");
        List<String> bhytNgoai = List.of("DN02", "DN04");

        List<String> commonString = findCommonPatients(bhytNoi, bhytNgoai);
        System.out.println("Test Case 2 Output: " + commonString);
    }
}