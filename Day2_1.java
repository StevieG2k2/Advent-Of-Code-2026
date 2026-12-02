import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String waypoints = "roygbv";
        int position = 0;
        int moves = 0;

        try{
            Scanner input = new Scanner(new File("input2.txt"));
            while(input.hasNextLine()) {
                String line = input.nextLine();
                for(int i = 0; i < line.length(); i++) {
                    char instruction = line.charAt(i);
                    do {
                        position++;
                        moves++;
                        if (position == waypoints.length()) {
                            position = position % waypoints.length();
                        }
                    }while(instruction != waypoints.charAt(position));
                }
            }
        } catch(FileNotFoundException  e) {}
        System.out.println(moves);
    }
}