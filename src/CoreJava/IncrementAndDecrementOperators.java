package CoreJava;

public class IncrementAndDecrementOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1. ++ --->  post increment by 1
		
		int a=1;
		int b=a++;
		System.out.println(a); // 2
		System.out.println(b); // 1
		b=a;
		System.out.println(b); //2
	
		// with negative number
		 int c=-2;
		 int d= c++;
		 System.out.println(c); // -1
		 System.out.println(d); // -2
		 
		 //2. pre increment
		 
		 int h=1;
		 int g=++h;
		 
		 System.out.println(h); //2
		 System.out.println(g); //2
		 
		 int p=-99;
		 int q=++p;
		 
		 System.out.println(p);//-98
		 System.out.println(q);// -98
		 
		 //3. post decrement
		 
		 int r=2;
		 int s=r--;
		 System.out.println(r); // 1
		 System.out.println(s); //2
		 
		 int x=-999;
		 int y =x--;
		 System.out.println(x); //-1000
		 System.out.println(y); //-999;
		 
		 //4. pre- decrement
		 
		 int u=2;
		 int v=--u;
		 System.out.println(u);// 1
		 System.out.println(v); //1
		 
		 int n=2;
		 System.out.println(n++); // 2 - first assign the value for println
		 System.out.println(n); //3
		 
		 int m=3;
		 System.out.println(++m);  // 4 first increase and assign 
		 System.out.println(++m); // 1+4 = 5
		 
		 
		 char b1='a';
		 char b2='b';
		 System.out.println(""+ b1 + "" + b2);  // for concatenation  -  ab
				 
			
	}

}
