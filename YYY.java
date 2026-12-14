public class YYY{
private String A="something";
public static class outer{
public void display(){
System.out.println("THIS IS AN HACKER");
}}
class inner{ 
public void display(){
System.out.println("MAYBE AN HACKER");
}}
public static void main(String[] args){
YYY.outer B=new YYY.outer();
B.display();

YYY y=new YYY();
YYY.inner C=y.new inner();
C.display();
}
}