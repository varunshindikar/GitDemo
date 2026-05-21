public class CoreJavaBrushUp {

	public static void main(String[] args) {
	
    int myNum = 5;
    String Website = "Varun Shindikar";
	char letter = 'v';
	double dec = 2.99;
	boolean	myCard = true;
	
	// System.out.print(myNum+"Varun Shindikar");
    // System.out.print(Website+"Varun Shindikar");
	
	// Arrays -
	int[] arr = new int[5];
	arr [0] = 1;
	arr [1] = 2;
	arr [2] = 3;
	arr [3] = 4;
	arr [4] = 5;

	int[] arr2 = {1,2,4,5,6,115,118,120,190,215,200,101,202,92,992,00,015,016};

    //for loop
	for(int i = 0; i< arr.length; i++)
	{
		System.out.println(arr[i]);
		
	}
	for(int i = 0; i< arr2.length; i++)
	
	{
		System.out.println(arr2[i]);	
	}
	
	String [] name = {"rahul", "sheety", "selenium"};	
	for (int i = 0; i<name.length; i++)	
	{		
		System.out.println(name[i]);
	}
  
	for( String s:name)
	{
	System.out.println(s);
	}
	}
}

