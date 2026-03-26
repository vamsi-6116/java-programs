import java.util.*;
class CollectionDemo
{
	public static void main(String args[])
	{
		List<String> names= new ArrayList<>();
		names.add("C");
		names.add("Java");
		names.add("C++");
		names.add("Python");
		System.out.println(names);
		Set<String> set = new HashSet<>(names);
		System,out.println(set);
		Map<Integer, String> map=new HashMap<>();
		map.put(1,"car")
		map.put(2,"cat")
	}
}

