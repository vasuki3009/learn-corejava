package corejava.record.practice.a1;

import java.util.Objects;

public class StudentClass {
	private final String name;
	private final String city;

	public StudentClass(String name, String city) {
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

	@Override
	public String toString() {
		return "StudentClass [name=" + name + ", city=" + city + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(city, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentClass other = (StudentClass) obj;
		return Objects.equals(city, other.city) && Objects.equals(name, other.name);
	}

}
