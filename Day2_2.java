import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String waypoints = "roygbv";
        int wppos = 0;
        int position = 0;
        int moves = 0;
        HashMap<Character, Integer> instructions = new HashMap<>();

        try{
            Scanner input = new Scanner(new File("input2.txt"));
            while(input.hasNextLine()) {
                String line = input.nextLine();
                for(int i = 0; i < line.length(); i++) {
                    char instruction = line.charAt(i);
                    if(instructions.containsKey(instruction)) {
                        instructions.put(instruction, instructions.get(instruction) + 1);
                    } else {
                        instructions.put(instruction, 1);
                    }
                }
                System.out.println(instructions);
                for(int i = 0; i < waypoints.length(); i++) {
                    char wp = waypoints.charAt(wppos);
                    if(instructions.containsKey(wp)) {
                        for(int j = 0; j < instructions.get(wp); j++) {
                            do {
                                position++;
                                moves++;
                                if (position == waypoints.length()) {
                                    position = position % waypoints.length();
                                }
                            }while(wp != waypoints.charAt(position));
                        }
                    }
                    wppos--;
                    if(wppos < 0) {
                        wppos += waypoints.length();
                    }
                }
            }
        } catch(FileNotFoundException  e) {}
        System.out.println(moves);
    }
}