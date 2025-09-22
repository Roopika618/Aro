package victory;

	abstract class Animal{
		 abstract void animalsound();
		 void sleep() {
			System.out.println("Zzz");
		}
	}

	class Pig extends Animal{
		 void animalsound() {
			System.out.println("The pig says:Wee wee");
		}
	}

	public class Abs{
		public static void main(String[] args) {
			Pig s = new Pig();
			s.sleep();
			s.animalsound();
		}
		
	}


	


