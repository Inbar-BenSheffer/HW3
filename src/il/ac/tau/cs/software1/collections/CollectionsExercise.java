package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character,Map<String,Integer>> helperMap = new HashMap<>();
		Map<Character, Integer> finalMap = new HashMap<>();

		//Initialize the helperMap
		for (Map<Character, Set<String>> map : mapsList)
		{
			for (Character key : map.keySet())
			{
				helperMap.putIfAbsent(key, new HashMap<>());
				for (String str : map.get(key))
				{
					Map<String, Integer> strMap = helperMap.get(key);
					strMap.putIfAbsent(str, 0);
					strMap.replace(str, strMap.get(str)+1);
				}
			}
		}


		for (Character key : helperMap.keySet())
		{
			finalMap.put(key, calculateMax(helperMap.get(key)));
		}




		return finalMap;
	}

	private static int calculateMax(Map<String,Integer> map)
	{
		int res = 0;

		for (int value : map.values())
		{
			if (value > res){
				res = value;
			}
		}

		return  res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, new WeirdCompare(p));
		return  sortedList;
	}

	public static class WeirdCompare implements Comparator<Integer>{
		private int prime;

		
		public WeirdCompare(int p)
		{
			this.prime = p;
		}

		@Override
		public int compare(Integer num1, Integer num2)
		{

			return Double.compare(Math.cos(num1%this.prime), Math.cos(num2%this.prime));
		}

	}
}
