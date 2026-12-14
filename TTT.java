abstract class A{
abstract int problem();
}
class B extends A{
private int age;
private int month;
public B(int age,int month){
this.age=age;
this.month=month;
}
int problem(){
return age*month;
}}
public class TTT{
public static void main(String[] args){
A a=new B(19,3);
System.out.println("Mt age is :"+a.problem());
}}