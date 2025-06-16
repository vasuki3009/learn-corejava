package corejava.record.practice.a1;

import java.util.Objects;

public class CarClass {
	private final String carname;
	private final String carcolor;
	
	
	public CarClass(String carname, String carcolor) {
		super();
		this.carname = carname;
		this.carcolor = carcolor;
	}


	public String getCarname() {
		return carname;
	}


	public String getCarcolor() {
		return carcolor;
	}


	@Override
	public int hashCode() {
		return Objects.hash(carcolor, carname);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CarClass other = (CarClass) obj;
		return Objects.equals(carcolor, other.carcolor) && Objects.equals(carname, other.carname);
	}

}
