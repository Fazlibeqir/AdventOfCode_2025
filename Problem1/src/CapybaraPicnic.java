import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class CapybaraPicnic{
    public static int maxGrup(int K, String list){
        String[] parts = list.split(",");
        int[] scores = new int[parts.length];
        for(int i = 0; i < parts.length; i++){
            scores[i] = Integer.parseInt(parts[i]);
        }
        Arrays.sort(scores);

        int left = 0;
        int maxSize = 0;
        for(int right = 0; right < scores.length; right++){
            while(scores[right] - scores[left] > K){
                left++;
            }
            int size = right - left+1;
            if(size >=2){
                maxSize = Math.max(maxSize, size);
            }
        }
        return maxSize;
    }
    public static void main(String[] args) {
        String fileName = "user_input.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            int K = Integer.parseInt(br.readLine().trim());
            String list = br.readLine().trim();
            System.out.println(maxGrup(K, list));
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }

    }
}