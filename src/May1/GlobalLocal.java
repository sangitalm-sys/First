package May1;

public class GlobalLocal {
	
	int a =9;
	public void f1() {
	int	a=90;
		System.out.println(a);
	}
	
	public void f3() {
		a=89;
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		GlobalLocal ob =new GlobalLocal();
		ob.f1();
		ob.f3();
	}

}
