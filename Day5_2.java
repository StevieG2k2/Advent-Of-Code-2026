import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int timeSum = 0;
        HashSet<Integer> times = new HashSet<>();
        times.add(0);
        try{
            Scanner input = new Scanner(new File("input5.txt"));
            while(input.hasNextLine()) {
                String[] line = input.nextLine().trim().split(" ");
                while(true) {
                    int a = times.size();
                    for (int i = 0; i < line.length; i++) {
                        HashSet<Integer> times2 = new HashSet<>();
                        for(int t : times){
                            times2.add(t);
                        }
                        for(int t : times2){
                            int time = buttonPress(line[i], t);
                            times.add(time);
                        }
                    }
                    if(a == times.size()) break;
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
        String s = "";
        switch(sbBtn.toString()) {
            case "1->9":
                return Integer.parseInt(sb.toString().replaceAll("1","9"));
            case "*7":
                s = (Integer.parseInt(sb.toString()) * 7) + "";
                if(s.length() > 4) {
                    return time;
                } else {
                    return Integer.parseInt(s);
                }
            case "oct":
                s = Integer.toOctalString(Integer.parseInt(sb.toString()));
                if(s.length() > 4) {
                    return time;
                } else {
                    return Integer.parseInt(s);
                }
            case "0->9":
                return Integer.parseInt(sb.toString().replaceAll("0","9"));
            case "3":
                s = sb.toString() + "3";
                if(s.length() > 4) {
                    return time;
                } else {
                    return Integer.parseInt(s);
                }
            case "bksp":
                if(sb.length() == 1){
                    s = "0";
                } else {
                    s = sb.delete(sb.length()-1, sb.length()).toString();
                }
                return Integer.parseInt(s);
            case "*9":
                s = (Integer.parseInt(sb.toString()) * 9) + "";
                if(s.length() > 4) {
                    return time;
                } else {
                    return Integer.parseInt(s);
                }
            case "/2":
                return Integer.parseInt(sb.toString()) / 2;
            case "6":
                s = sb.toString() + "6";
                if(s.length() > 4) {
                    return time;
                } else {
                    return Integer.parseInt(s);
                }
            default: break;
        }
        return 0;
    }
}