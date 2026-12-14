class A{
public void watch(){
System.out.println("I am watching");
}
public void see(){
System.out.println("I am seeing");
}
}
class B extends A{
public void watch(){
System.out.println("agin i am watching");
}}
public class UUU{
public static void main(String[] args){
A b=new B();
b.watch();
b.see();
}}