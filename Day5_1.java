import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int timeSum = 0;
        HashSet<Integer> times = new HashSet<>();
        try{
            Scanner input = new Scanner(new File("input5.txt"));
            while(input.hasNextLine()) {
                String[] line = input.nextLine().trim().split(" ");
                for (int i = 0; i < line.length; i++) {
                    for (int j = 0; j < line.length; j++) {
                        for (int k = 0; k < line.length; k++) {
                            int time = 0;
                            time = buttonPress(line[i], time);
                            time = buttonPress(line[j], time);
                            time = buttonPress(line[k], time);
                            times.add(time);
                        }
                    }
                }
            }
        } catch(FileNotFoundException  e) {}
        for(int i : times) {
            timeSum += i;
        }
        System.out.println(timeSum);
    }

    public static int buttonPress(String button, int time) {
        StringBuilder sbBtn = new StringBuilder(button);
        StringBuilder sb = new StringBuilder(time + "");
        sbBtn.delete(0,1);
        sbBtn.delete(button.length()-2, button.length()-1);
        switch(sbBtn.toString()) {
            case "1->9":
                return Integer.parseInt(sb.toString().replaceAll("1","9"));
            case "*7":
                return Integer.parseInt(sb.toString()) * 7;
            case "oct":
                return Integer.parseInt(Integer.toOctalString(Integer.parseInt(sb.toString())));
            case "0->9":
                return Integer.parseInt(sb.toString().replaceAll("0","9"));
            case "3":
                return Integer.parseInt(sb.toString() + "3");
            case "bksp":
                String s;
                if(sb.length() == 1){
                    s = "0";
                } else {
                    s = sb.delete(sb.length()-1, sb.length()).toString();
                }
                return Integer.parseInt(s);
            case "*9":
                return Integer.parseInt(sb.toString()) * 9;
            case "/2":
                return Integer.parseInt(sb.toString()) / 2;
            case "6":
                return Integer.parseInt(sb.toString() + "6");
            default: break;
        }
        return 0;
    }
}