class Student {
 private int rollno;
 private String name;
 private String address;

  Student(String name, int rollno, String address){
    this.name = name;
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

  @Override 
  public String toString(){
    return "Student name: " + name + " | Roll number: " + rollno + " | Address: " + address;
  }
}