import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int squares = 0;
        List<String> grid = new ArrayList<>();
        try{
            Scanner input = new Scanner(new File("input3.txt"));
            while(input.hasNextLine()) {
                grid.add(input.nextLine().trim());
            }
            int size = grid.get(0).length();
            for (int i = 0; i < size-1; i++) {
                for (int j = 0; j < size-1; j++) {
                    String line = grid.get(i);
                    int k = 0;
                    while(true) {
                        k++;
                        if (i+k > size-1 || j+k > size-1) break;
                        String line2 = grid.get(i+k);
                        int l = -1;
                        while(true) {
                            l++;
                            if (l == k) break;
                            String line3 = grid.get(i+l);
                            String line4 = grid.get(i+k-l);
                            if (line.charAt(j+l) == '.' || line3.charAt(j+k) == '.' || line4.charAt(j) == '.' || line2.charAt(j+k-l) == '.') continue;
                            squares++;
                            // System.out.println(i+" "+j+" "+k+" "+l);
                        }
                    }
                }
            }
        } catch(FileNotFoundException  e) {}
        System.out.println(squares);
    }
}