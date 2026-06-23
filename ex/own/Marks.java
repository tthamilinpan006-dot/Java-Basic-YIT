class Marks{
	public static void main(String args[]){
		int a=90;
		System.out.println("Your Mark :"+a);
		
		int x=100;
		int y=0;
		int z=50;
		if ((x>a)&&(z<=a)&&(a>y)){
			System.out.println("Pass");
		
		}
		else if((x>a)&&(z>a)&&(a>y)){
			System.out.println("Fail");
		}
		else{
			System.out.println("Plese Check Your Marks...");
		}
	}
} 