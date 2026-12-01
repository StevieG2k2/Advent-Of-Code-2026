import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) {
		HashMap<Integer, Integer> map = new HashMap<>();
		HashMap<Integer, List> agcMap = new HashMap<>();
		int result = 0;
		List<Integer> ids = new ArrayList<>();
		try{
			Scanner input = new Scanner(new File("input1.txt"));
			while(input.hasNextLine()) {
				int id = Integer.parseInt(input.nextLine());
				if (map.containsKey(id)) {
					map.put(id, map.get(id)+1);
				} else {
					map.put(id, 1);
				}
			}
			for (Integer id : map.keySet()) {
				if (agcMap.containsKey(map.get(id))) {
					agcMap.get(map.get(id)).add(id);
				} else {
					agcMap.put(map.get(id), new ArrayList<>());
					agcMap.get(map.get(id)).add(id);
				}
			}
			//System.out.println(agcMap);
			for (List l : agcMap.values()) {
				ids.addAll(l);
			}
			//System.out.println(ids);
			for (int i = ids.size()-1; i > ids.size()-4; i--) {
				if (result == 0) {
					result = ids.get(i);
				} else {
					result = result * ids.get(i);
				}
			}
			System.out.println(result);
		} catch(FileNotFoundException  e) {}
	}
}