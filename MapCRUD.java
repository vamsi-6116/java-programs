import java.util.*;
class MapCRUD
{
		public static void main(String args[])
		{
			HashMap<Integer,String> hmap=new HashMap<>();
		  	//create
			heap.put(1,"Java");
			heap.put(2,"C");
			heap.put(3,"C++");
			System.out.println(hmap);
			//read
			for(Map.Entry<Integer, String> entry : hmap.entrySet())
			{
				System.out.println(entry.getKey()+ "--->" +entry.getValue());
			}
			//update
			hmap.put(2,"pyton");
			System.out.println("After updating Key 2" +hmap.get(2));
			//delete
			hmap.remove(1);
			System.out.println(hmap);
		}	
}