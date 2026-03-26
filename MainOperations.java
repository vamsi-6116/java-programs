import mypack.Operations;
class MainOperations
{
	public static void main(String args[])
{
	Operations op= new Operations();
	System.out.println("addition:"+op.add(2,3));
	System.out.println("subtraction:"+op.sub(2,3));
	System.out.println("multiply:"+op.mul(2,3));
}
}