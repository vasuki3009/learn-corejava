package corejava.oops.composition.examples.a1;

public class Person {
	public String name;
	public Address address;
	public City city;

	@Override
	public String toString() {
		return "Person [name=" + name + ", address=" + address + ", city=" + city + "]";
	}

}
