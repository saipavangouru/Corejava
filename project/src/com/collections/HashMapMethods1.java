package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapMethods1 {

	public static void main(String[] args) {
		Map<String,String> map=new HashMap<>();
		map.put("TG", "Telangana");
		map.put("AP", "Andhra Pradesh");
		map.put("TN", "Tamil Nadu");
		map.put("KA", "Karnataka");
		map.put("KL", "Kerala");
		
		Set<Entry<String,String>> entries=map.entrySet();
		for(Entry<String,String> entry:entries) {
			System.out.println(entry.getKey()+" = "+entry.getValue());
		}
		System.out.println(map);
		System.out.println(map.containsKey("TN"));
		System.out.println(map.containsValue("Kerala"));
		System.out.println(map.get("KA"));
		System.out.println(map.isEmpty());
		System.out.println(map.keySet());
		System.out.println(map.values());

	}

}
