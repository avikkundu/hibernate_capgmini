package CoreJava.aggregation;

public class College {
	
	private String name;
	private String location;
	private Student student;
	private Trainer trainer;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	public Trainer getTrainer() {
		return trainer;
	}
	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	@Override
	public String toString() {
		return "College [name=" + name + ", location=" + location + ", student=" + student + ", trainer=" + trainer
				+ "]";
	}
	public College(String name, String location, Student student, Trainer trainer) {
		super();
		this.name = name;
		this.location = location;
		this.student = student;
		this.trainer = trainer;
	}
	
	

}
