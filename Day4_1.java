import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int instructions = 0;
        String possibleInstr = "roygbv";
        try{
            Scanner input = new Scanner(new File("input4.txt"));
            while(input.hasNextLine()) {
                String line = input.nextLine().trim();
                for(int i = 1; i <= line.length(); i++) {
                    HashMap<Integer, List<Character>> map = new HashMap<>();
                    Boolean isWrong = false;
                    for(int j = 0; j < line.length(); j++) {
                        if(line.charAt(j) == '?') continue;
                        if(map.keySet().contains(j%i)) {
                            if(map.get(j%i).contains(line.charAt(j))) continue;
                            List<Character> l = map.get(j%i);
                            l.add(line.charAt(j));
                            map.put(j%i, l);
                            if(map.get(j%i).size() > 1) {
                                isWrong = true;
                                break;
                            }
                        } else {
                            List<Character> l = new ArrayList<>();
                            l.add(line.charAt(j));
                            map.put(j%i, l);
                        }
                    }
                    if(isWrong) continue;
                    instructions += i;
                    break;
                }
            }
        } catch(FileNotFoundException  e) {}
        System.out.println(instructions);
    }
}