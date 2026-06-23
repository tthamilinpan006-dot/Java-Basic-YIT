class Salary {
	public static void main(String args[]){
		int x=120000;
		System.out.println("Your Salary :"+x);
			if (x>100000){
				System.out.println("Your Tax :"+(x*0.03));
				System.out.println("Finall Salary :"+(x-x*0.03));
			}
	}
}