class student 
{
int rollno;
String name;
void displayDetails()
{
System.out.println("roll number :"+rollno);
System.out.println("name :"+name);
}
public static void main(String args[])
{
student s1 = new student();
s1.rollno = 101 ;
s1.name ="Ganesh";
s1.displayDetails();
}
}
