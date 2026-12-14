class A{
private int age;
private String name;
public A(int age,String name){
this.name=name;
this.age=age;
}
public String getName(){
return name;
}
public int intAge(){
return age;
}
public void display(){
System.out.println("NAME:"+name+"AGE:"+age);
}}
public class XXX{
public static void main(String args[]){
A[] a=new A[3];
a[1]=new A(19,"Sami");
a[2]=new A(20,"Sam");
a[3]=new A(21,"Sa");
for(int i=0;i<a.length;i++){
a[i].display();
}}} 