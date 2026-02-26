import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class bai02 {
    public static void main(String[] args) {

        List<String> drugs = new ArrayList<>(Arrays.asList(
                "Paracetamol", "Ibuprofen", "Panadol",
                "Paracetamol", "Aspirin", "Ibuprofen"
        ));

        System.out.println("Input: " + drugs);

        TreeSet<String> set = new TreeSet<>(drugs);

        List<String> result = new ArrayList<>(set);

        System.out.println("Output: " + result);
    }
}