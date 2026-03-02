import java.util.ArrayList;

class ArrayListExample
{
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<>();
		list.add(34);
		list.add(45);
		list.add(36);
		list.add(39);
		
		
		list.set(1,100);
		list.remove(3);
		
		for(int i : list)// for each
		{
			System.out.print(i+" ");
		}
		
		
		System.out.println(list.contains(90));
		//list.size(); // return the size of list
		//list.clear();// It clears the list
		System.out.println(list.isEmpty());
		
	}
}
//Styudy on topics
//Wrapper classes
//Primitive types V/s Reference type