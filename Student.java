public class Student {
 private int rollno;
 private String name;
 private String address;

  public Student(String name, int rollno, String address){
    this.name = validateName(name);
    this.rollno = rollno;
    this.address = address;
  }

  //getters
  public String getName() {
    return name;
  }

  public int getRollNo() {
    return rollno;
  }

  public String getAddress() {
    return address;
  }

  private String validateName(String name) {
    if (name == null || name.trim().isEmpty()){
      throw new IllegalArgumentException("Name cannot be empty.");
    }
    return name.trim();
  }

  @Override 
  public String toString(){
    return  name + " | " + rollno + " |  " + address;
  }
}