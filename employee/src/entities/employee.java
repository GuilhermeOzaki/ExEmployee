package entities;

public class employee {
	private int id;
	private String name;
	private double salary;
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public String toString(){
		return id 
				+ ", "
				+ name
				+ ", "
				+ salary;
	}
}
