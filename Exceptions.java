class ExceptionsArrayIndexOutofBounds
{
	public static void main(String[] args)
	{
		int a=20;
		int b=5;
		
		try
		{
			int c=a/b;
			System.out.println(c);

			int arr[]=new int[5];
			arr[2]=10;
		}
		catch(ArithmeticException e)
		
		{
			System.out.println("Can't divide with Zero");
		}
		catch(ArrayIndexOutofBoundsException e)
		{
			System.out.println("Araay Index error!!!");
		}
		finally
		{
			System.out.println("Thankyou!!!");
		}

	}
}