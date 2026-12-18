class C3
{
int a=12;
public void show()
{
System.out.println("in c3");
}
}
class c2
{
public static void main(String args[])
{
C3 c=new C3();
System.out.println(c.a);
c.show();
}
}