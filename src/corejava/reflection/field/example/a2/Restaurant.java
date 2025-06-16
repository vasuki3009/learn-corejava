package corejava.reflection.field.example.a2;

public class Restaurant {
	private final String name;
	private String city;

	public Restaurant(String name, String city) {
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
