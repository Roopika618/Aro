package victory;

public class Multilevel {
	Multilevel(){
		int a =20;
		int b = 49;
		System.out.println(a+b);
	}
}
class Troo extends Multilevel{
	Troo(){
		int a = 43;
		int b = 89;
		System.out.println(a-b);
	}
}
class Thala extends Troo{
	Thala(){
		int a=89;
		int b=55;
		System.out.println(a/b);
	}
	public static void main(String[] args) {
		Thala n = new Thala();
		
	}
}
