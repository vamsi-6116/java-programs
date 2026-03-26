import java.util.*;
class HashTableCRUD
{
	public static void main(String args[])
	{
		Hashtable<Integer,String> hmap=new Hashtable<>();
		//create
		hmap.put(1,"java");
		hmap.put(2,"c++");
		//Read
		System.out.println("Value of Key1: "+hmap.get(1));
		//update
		hmap.put(2,"p");
		System.out.println("After updating" +hmap.get(2));
		//Delete
		hmap.remove(1);
		System.out.println(hmap);
	}
}