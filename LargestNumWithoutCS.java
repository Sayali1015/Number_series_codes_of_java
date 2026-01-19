class LargestNumWithoutCS 
{
	public static void main(String[] args) 
	{
		int a=10;
		int b = 42;
		int c = 19;
		int res = a>b ? (a>c? a:c):(b>c?b:c);
		System.out.println(res  + " is a largest");
	}
}
