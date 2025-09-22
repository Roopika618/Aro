package victory;

public class Encaps {
	private String name;
	private int phno;
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public int getPhno()
	{
		return phno;
	}
	public void setPhno(int phno)
	{
		this.phno=phno;
	}

	public static void main(String[] args) {
		Encaps s = new Encaps();
		s.setName("Roopika");
		s.setPhno(2345765);
		System.out.println("Name:  "+s.getName());
		System.out.println("Phone number "+s.getPhno());

	}

}
