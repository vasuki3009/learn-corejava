package corejava.reflection.field.practice.a1;

public class Textile {

	private final String name;
	private String city;

	public Textile(String name, String city) {
		super();
		this.name = name;
		this.city = city;
	}

	public String getName() {
		return name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

}
