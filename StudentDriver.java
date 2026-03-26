import java.util.*;
class StudentDriver
{
		public static void main(String args[])
		{
			ArrayList<Studentinfo> li = new ArrayList<>();
			li.add(new Studentinfo(1,"Bharath");
			li.add(new Studentinfo(2,"Rakesh");
			li.add(new Studentinfo(3,"Raju");
			Collections.sort(li, new NameComparator());
			System.out.println(li);
		}
}