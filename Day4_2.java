import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int instructions = 0;
        String possibleInstr = "roygbv";
        String barcode = "";
        try{
            Scanner input = new Scanner(new File("input4.txt"));
            while(input.hasNextLine()) {
                barcode += input.nextLine().trim();
            }
            for(int i = 1; i <= barcode.length(); i++) {
                HashMap<Integer, List<Character>> map = new HashMap<>();
                Boolean isWrong = false;
                for(int j = 0; j < barcode.length(); j++) {
                    if(barcode.charAt(j) == '?') continue;
                    if(map.keySet().contains(j%i)) {
                        if(map.get(j%i).contains(barcode.charAt(j))) continue;
                        List<Character> l = map.get(j%i);
                        l.add(barcode.charAt(j));
                        map.put(j%i, l);
                        if(map.get(j%i).size() > 1) {
                            isWrong = true;
                            break;
                        }
                    } else {
                        List<Character> l = new ArrayList<>();
                        l.add(barcode.charAt(j));
                        map.put(j%i, l);
                    }
                }
                if(isWrong) continue;
                instructions += i;
                break;
            }
        } catch(FileNotFoundException  e) {}
        System.out.println(instructions);
    }
}