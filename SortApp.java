import java.util.*;
import java.io.*;

class SortApp{
  public static void main(String[] args){
    ArrayList<Student> studentList = new ArrayList<>(10);

    studentList.add(new Student("Hannah", 66, "300 Happy Pl."));
    studentList.add(new Student("Zac", 37, "675 Pod Race Ave"));
    studentList.add(new Student("ben", 67, "123 Triad Way"));
    studentList.add(new Student("Josh", 45, "345 Mashle St."));
    studentList.add(new Student("Sean", 87, "586 Toe St."));
    studentList.add(new Student("JeneSsa", 98, "890 Consious Pl."));
    studentList.add(new Student("Rob", 73, "567 Onion Rd"));
    studentList.add(new Student("Billy", 34, "578 Cervs St."));
    studentList.add(new Student("Phil", 42, "444 Turbo Granny St."));
    studentList.add(new Student("Jade", 72, "333 Moon Prisim Pl."));

    System.out.println("Unsorted List:");
    printList(studentList);
    System.out.println("--------------------------------------");

    System.out.println("Name Sort: ");
    SelectionSort.selectionSort(studentList, new NameComparator()); // sort by name
    printList(studentList);
    System.out.println("--------------------------------------");
    
    System.out.println("Roll Number Sort: ");
    SelectionSort.selectionSort(studentList, new RollNoComparator()); // sort by roll number
    printList(studentList);
    System.out.println("--------------------------------------");
   
  }
  static void printList(ArrayList<Student> studentList){
    // System.out.println("Student name | Roll Number | Address");
    for (Student student : studentList) {
      System.out.println(student.toString());
    }
  }
}