import java.util.HashMap;
import java.util.Map;

public class CountFrequency {
    public static void main(String args[]) {
        int[] arr = {1,2,1,4,3,4,3,3,3};

        Map<Integer,Integer> hash = new HashMap<>();

        for(int num : arr) {
            hash.put(num, hash.getOrDefault(num,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry : hash.entrySet()) {
            System.out.println(entry.getKey() + " : "+entry.getValue());
        }
    }
}
