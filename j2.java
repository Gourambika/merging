class Pen
{
	String model="trimax";
	String brand="Reynolds";
	int price=40;
	
	public static void main(String[] args)
	{
		//objects creation
		Pen P1 = new Pen();
		Pen P2 = new Pen();
		Pen P3 = new Pen();
		
		//printing the details of P1
		System.out.println("model:" + P1.model);
		System.out.println("brand:" + P1.brand);
		System.out.println("price:" + P1.price);
		
		System.out.println();
		
		//re-initialization of variables in P2 objects
		P2.model="fine grip";
		P2.brand="cello";
		P2.price=10;
		
		//printing the details of P2
		System.out.println("model:" + P2.model);
		System.out.println("brand:" + P2.brand);
		System.out.println("price:" + P2.price);
		System.out.println(); 
		
		//printing the details of the P3
		System.out.println("model:" + P3.model);
		System.out.println("brand:" + P3.brand);
		System.out.println("price:" + P3.price);
		
	}
}
