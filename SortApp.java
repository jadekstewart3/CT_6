import java.util.*;
import java.io.*;

class SortApp{

  public static void main(String[] args){
    ArrayList<Student> studentList = new ArrayList<>(10);

    studentList.add(new Student("Hannah", 66, "300 Happy Pl."));
    studentList.add(new Student("Zac", 37, "675 Pod Race Ave"));
    studentList.add(new Student("Ben", 67, "123 Triad Way"));
    studentList.add(new Student("Josh", 45, "345 Mashle St."));
    studentList.add(new Student("Sean", 87, "586 Toe St."));
    studentList.add(new Student("Jenessa", 98, "890 Consious Pl."));
    studentList.add(new Student("Rob", 73, "567 Onion Rd"));
    studentList.add(new Student("Billy", 34, "578 Cervs St."));
    studentList.add(new Student("Phil", 42, "444 Turbo Granny St."));
    studentList.add(new Student("Jade", 72, "333 Moon Prisim Pl."));
  }
}