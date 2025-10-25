class Courses{
  String cName;
  int cFee;
  Courses(String cName, int cFee){
    this.cName=cName;
    this.cFee=cFee;
  }
}

class Student{
  int sNo;
  String sName;
  Courses c1;
  Student(int sNo,String sName, Courses c1){
    this.sNo=sNo;
    this.sName=sName;
    this.c1=c1;
  }

  void display(){
    System.out.println(sNo+" "+ sName);
    System.out.println(c1.cName+" "+ c1.cFee);
  }
}

public class Example {
  public static void main(String[] args) {
    Courses b1=new Courses("Fullstack", 20000);
    Student s1=new Student(101, "krishna",b1);
    s1.display();
  }
}