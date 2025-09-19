import problems.TwoSum;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Example: Two Sum test
        TwoSum solver = new TwoSum();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(solver.twoSum(nums, target)));
    }
}
