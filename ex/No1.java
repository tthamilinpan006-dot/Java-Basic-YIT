class No1{
	public static void main(String args[]){
		int x =10;
		x+=5;
	    System.out.println("x+=5 :"+x);
		x-=3;
		System.out.println("x-=3 :"+x);
		x*=2;
		System.out.println("x*=2 :"+x);
		x/=2;
		System.out.println("x/=2 :"+x);
		
		int a=5;
		int b=10;
		int c=15;
		System.out.println("a<b&&b<c :"+(a<b&&b<c));
		System.out.println("a>b||b<c :"+(a>b||b<c));
	    System.out.println("!(a<b) :"+(!(a<b)));
		
		int y=5;
		y++;
		System.out.println("y++ :"+y);
		++y;
		System.out.println("++y :"+y);
		y--;
		System.out.println("y-- :"+y);
		--y;
		System.out.println("--y :"+y);
		
		
		int p=7;
		int q=3;
		System.out.println("p++*--q+p :"+(p++*--q+p));
		
		
		
		
		int r=5;
		int s=10;
		int t=15;
		System.out.println("(r<s&&s<s)||(r>t) :"+((r<s&&s<t)||(r>s)));
		System.out.println("!(r<s&&s<t) :"+(!(r<s&&s<t)));
		
		
		
		
	}
}